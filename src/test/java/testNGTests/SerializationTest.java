package testNGTests;

import static org.learn.serialization.SerializationUtil.deserialize;
import static org.learn.serialization.SerializationUtil.deserializeFromJson;
import static org.learn.serialization.SerializationUtil.deserializeFromXml;
import static org.learn.serialization.SerializationUtil.serialize;
import static org.learn.serialization.SerializationUtil.serializeToJson;
import static org.learn.serialization.SerializationUtil.serializeToXml;

import java.io.File;
import org.learn.serialization.Person;
import org.testng.annotations.Test;

public class SerializationTest {

  // Utility to ensure output directory exists
  private void ensureOutputDir() {
    File outputDir = new File("outputTests");
    if (!outputDir.exists()) {
      boolean created = outputDir.mkdirs();
      if (!created) {
        throw new RuntimeException("Failed to create outputTests directory.");
      }
    }
  }

  /**
   * Demonstrates serialization and deserialization of a Person object in binary format.
   */
  @Test(priority = 1, groups = {"binary"})
  public void testBinarySerialization() {
    ensureOutputDir();
    Person person = new Person("Alice", 25);
    String binaryFile = "outputTests/person.txt";

    // Binary serialization
    serialize(person, binaryFile);

    // Binary deserialization
    Person personFromBinary = deserialize(binaryFile, Person.class);
    if (personFromBinary != null) {
      System.out.printf("Deserialized from binary: Name = %s, Age = %d\n",
          personFromBinary.getName(), personFromBinary.getAge());
    }
  }

  /**
   * Demonstrates serialization and deserialization of a Person object in JSON format.
   */
  @Test(priority = 2, groups = {"json"})
  public void testJsonSerialization() {
    ensureOutputDir();
    Person person = new Person("Alice", 25);
    String jsonFile = "outputTests/person.json";

    // JSON serialization
    serializeToJson(person, jsonFile);

    // JSON deserialization
    Person personFromJson = deserializeFromJson(jsonFile, Person.class);
    if (personFromJson != null) {
      System.out.printf("Deserialized from JSON: Name = %s, Age = %d\n",
          personFromJson.getName(), personFromJson.getAge());
    }
  }

  /**
   * Demonstrates serialization and deserialization of a Person object in XML format.
   */
  @Test(priority = 3, groups = {"xml"})
  public void testXmlSerialization() {
    ensureOutputDir();
    Person person = new Person("Alice", 25);
    String xmlFile = "outputTests/person.xml";

    // XML serialization
    serializeToXml(person, xmlFile);

    // XML deserialization
    Person personFromXml = deserializeFromXml(xmlFile, Person.class);
    if (personFromXml != null) {
      System.out.printf("Deserialized from XML: Name = %s, Age = %d\n",
          personFromXml.getName(), personFromXml.getAge());
    }
  }
}
