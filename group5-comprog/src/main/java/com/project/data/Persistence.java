package com.project.data;

import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.*;
import java.util.Objects;

public class Persistence {

    public static void save(Object object, String filePath) throws IOException {
        // Serialize object to XML using XMLEncoder
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        XMLEncoder encoder = new XMLEncoder(outputStream);
        encoder.writeObject(object);
        encoder.close();

        byte[] xmlData = outputStream.toByteArray();

        // Save the byte array to a file
        File file = new File(filePath);
        FileOutputStream fos = new FileOutputStream(file);
        fos.write(xmlData);
        fos.close();
    }

    public static <T> T read(String filePath, Class<T> clazz) throws IOException {
        // Deserialize XML data back to object using XMLEDecoder
        File file = new File(filePath);
        FileInputStream fis = new FileInputStream(file);
        byte[] dataFromFile = new byte[(int) file.length()]; // Read entire file into byte array
        fis.read(dataFromFile);
        fis.close();

        ByteArrayInputStream inputStream = new ByteArrayInputStream(dataFromFile);
        XMLDecoder decoder = new XMLDecoder(inputStream);
        Object object = decoder.readObject();
        decoder.close();

        return Objects.nonNull(object) ? clazz.cast(object) : null;
    }
}
