package com.project.data;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class Students {

    // Record id & Student object key-value pair
    private LinkedHashMap<String, Student> students;

    public Students(){
        students = new LinkedHashMap<>();
    }

    public LinkedHashMap<String, Student> getStudents() {
        return students;
    }

    public void setStudents(LinkedHashMap<String, Student> students) {
        this.students = students;
    }

    public void insert(Student student){
        String recordId = String.valueOf(System.nanoTime());
        students.put(recordId, student);
    }

    public void update(String recordId, Student student){
        students.put(recordId, student);
    }

    public void delete(String recordId){
        students.remove(recordId);
    }

    public void delete(Student student){
        String recordId = students.entrySet().stream()
                .distinct()
                .filter(entry -> entry.getValue().getId().equals(student.getId()))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        students.remove(recordId);
    }

    public Student getStudent(String recordId){
        return students.get(recordId);
    }

    public Student findByStudentId(String studentId){
        String recordId = students.entrySet().stream()
                .distinct()
                .filter(entry -> entry.getValue().getId().equals(studentId))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        return Objects.nonNull(recordId) && !recordId.isEmpty() ? students.get(recordId) : null;
    }

    public List<Student> findByAny(String keyword){
        return students.entrySet().stream()
                .distinct()
                .filter(entry ->
                        entry.getValue().getId().contains(keyword) ||
                        entry.getValue().getName().contains(keyword) ||
                        entry.getValue().getEmail().contains(keyword))
                .map(Map.Entry::getValue)
                .collect(Collectors.toList());
    }

    public List<Student> findExact(String keyword){
        return students.entrySet().stream()
                .distinct()
                .filter(entry ->
                        entry.getValue().getId().equals(keyword) ||
                        entry.getValue().getName().equalsIgnoreCase(keyword) ||
                        entry.getValue().getEmail().equalsIgnoreCase(keyword))
                .map(Map.Entry::getValue)
                .collect(Collectors.toList());
    }
}
