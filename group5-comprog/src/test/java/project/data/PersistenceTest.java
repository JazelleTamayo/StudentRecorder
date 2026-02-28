package project.data;

import com.project.data.Persistence;
import com.project.data.Student;
import com.project.data.Students;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Random;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class PersistenceTest {

    private String testFileName;

    @BeforeAll
    public void setup(){
        testFileName = "temp-file-" + new Random().nextInt(1000);
    }

    @Test
    public void testSave() throws IOException {
        String studentId = UUID.randomUUID().toString();
        Student student = new Student();
        student.setId(studentId);
        student.setName("NAME-" + new Random().nextInt(1000));
        student.setAge(new Random().nextInt(4) + 18);
        student.setEmail("email" + new Random().nextInt(1231) + "@gmail.com");
        student.setYearLevel(new Random().nextInt(4) + 1);

        Students students = new Students();
        students.insert(student);

        Persistence.save(students, testFileName);
        assertTrue(new File(testFileName).exists()); // test if file was created

        String content = new String (Files.readAllBytes(Paths.get(testFileName)));
        assertNotNull(content);
        assertFalse(content.isEmpty());
        assertTrue(content.contains(studentId));
        assertTrue(content.contains("NAME-"));
    }

    @Test
    public void testRead() throws IOException {
        String studentId = UUID.randomUUID().toString();
        String name = "NAME-" + new Random().nextInt(1000);
        Student student = new Student();
        student.setId(studentId);
        student.setName(name);
        student.setAge(new Random().nextInt(4) + 18);
        student.setEmail("email" + new Random().nextInt(1231) + "@gmail.com");
        student.setYearLevel(new Random().nextInt(4) + 1);

        File file = new File(testFileName);
        Students students = file.exists() ? Persistence.read(testFileName, Students.class) : new Students();
        assertNotNull(students);
        students.insert(student);

        Persistence.save(students, testFileName);
        assertTrue(new File(testFileName).exists()); // test if file was created

        Students updatedStudents = Persistence.read(testFileName, Students.class);
        assertNotNull(updatedStudents);
        Student latestStudent = updatedStudents.findByStudentId(studentId);
        assertNotNull(latestStudent);
        assertEquals(studentId, latestStudent.getId());
        assertEquals(name, latestStudent.getName());
    }

    @AfterAll
    public void cleanup(){
        new File(testFileName).delete();
    }
}
