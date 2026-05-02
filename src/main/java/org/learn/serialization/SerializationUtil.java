package org.learn.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import java.io.*;

/**
 * Utility class for generic object serialization and deserialization with improved resource management and flexibility.
 */
public class SerializationUtil {

    /**
     * Serializes any Serializable object to the specified file path as binary.
     * @param obj the object to serialize
     * @param filePath the file path to write the object to
     * @return true if serialization is successful, false otherwise
     */
    public static boolean serialize(Object obj, String filePath) {
        if (!(obj instanceof Serializable)) {
            System.err.println("Object must implement Serializable.");
            return false;
        }
        try (FileOutputStream fileOut = new FileOutputStream(filePath);
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
            out.writeObject(obj);
            System.out.println("Serialized data is saved in " + filePath);
            return true;
        } catch (IOException e) {
            System.err.println("Serialization failed: " + e.getMessage());
            return false;
        }
    }

    /**
     * Serializes an object to JSON format and writes to the specified file.
     * @param obj the object to serialize
     * @param filePath the file path to write the JSON to
     * @return true if serialization is successful, false otherwise
     */
    public static boolean serializeToJson(Object obj, String filePath) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), obj);
            System.out.println("Serialized JSON is saved in " + filePath);
            return true;
        } catch (IOException e) {
            System.err.println("JSON serialization failed: " + e.getMessage());
            return false;
        }
    }

    /**
     * Serializes an object to XML format and writes to the specified file.
     * @param obj the object to serialize
     * @param filePath the file path to write the XML to
     * @return true if serialization is successful, false otherwise
     */
    public static boolean serializeToXml(Object obj, String filePath) {
        XmlMapper xmlMapper = new XmlMapper();
        try {
            xmlMapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), obj);
            System.out.println("Serialized XML is saved in " + filePath);
            return true;
        } catch (IOException e) {
            System.err.println("XML serialization failed: " + e.getMessage());
            return false;
        }
    }

    /**
     * Deserializes an object from the specified file path as binary.
     * @param filePath the file path to read the object from
     * @param clazz the expected class type
     * @param <T> the type of the object
     * @return the deserialized object, or null if failed
     */
    public static <T> T deserialize(String filePath, Class<T> clazz) {
        try (FileInputStream fileIn = new FileInputStream(filePath);
             ObjectInputStream in = new ObjectInputStream(fileIn)) {
            Object obj = in.readObject();
            if (clazz.isInstance(obj)) {
                return clazz.cast(obj);
            } else {
                System.err.println("Deserialized object is not of type " + clazz.getName());
                return null;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Deserialization failed: " + e.getMessage());
            return null;
        }
    }

    /**
     * Deserializes an object from JSON file.
     * @param filePath the file path to read the JSON from
     * @param clazz the expected class type
     * @param <T> the type of the object
     * @return the deserialized object, or null if failed
     */
    public static <T> T deserializeFromJson(String filePath, Class<T> clazz) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), clazz);
        } catch (IOException e) {
            System.err.println("JSON deserialization failed: " + e.getMessage());
            return null;
        }
    }

    /**
     * Deserializes an object from XML file.
     * @param filePath the file path to read the XML from
     * @param clazz the expected class type
     * @param <T> the type of the object
     * @return the deserialized object, or null if failed
     */
    public static <T> T deserializeFromXml(String filePath, Class<T> clazz) {
        XmlMapper xmlMapper = new XmlMapper();
        try {
            return xmlMapper.readValue(new File(filePath), clazz);
        } catch (IOException e) {
            System.err.println("XML deserialization failed: " + e.getMessage());
            return null;
        }
    }

    /**
     * Demonstrates serialization and deserialization of a Person object.
     */
    public static void main(String[] args) {
        // Ensure outputTests directory exists
        File outputDir = new File("outputTests");
        if (!outputDir.exists()) {
            boolean created = outputDir.mkdirs();
            if (!created) {
                System.err.println("Failed to create outputTests directory.");
                return;
            }
        }
        Person person = new Person("Alice", 25);
        String binaryFile = "outputTests/person.txt";
        String jsonFile = "outputTests/person.json";
        String xmlFile = "outputTests/person.xml";

        // Binary serialization
        serialize(person, binaryFile);
        // JSON serialization
        serializeToJson(person, jsonFile);
        // XML serialization
        serializeToXml(person, xmlFile);

        // Binary deserialization
        Person personFromBinary = deserialize(binaryFile, Person.class);
        if (personFromBinary != null) {
            System.out.printf("Deserialized from binary: Name = %s, Age = %d\n", personFromBinary.getName(), personFromBinary.getAge());
        }
        // JSON deserialization
        Person personFromJson = deserializeFromJson(jsonFile, Person.class);
        if (personFromJson != null) {
            System.out.printf("Deserialized from JSON: Name = %s, Age = %d\n", personFromJson.getName(), personFromJson.getAge());
        }
        // XML deserialization
        Person personFromXml = deserializeFromXml(xmlFile, Person.class);
        if (personFromXml != null) {
            System.out.printf("Deserialized from XML: Name = %s, Age = %d\n", personFromXml.getName(), personFromXml.getAge());
        }
    }
}
