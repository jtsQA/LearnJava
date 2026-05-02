package org.learn.serialization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SerializationAndDeserializationTest {

  public static void main(String[] args) {
    serializeObject();
    deserializeObject();
  }

  private static void serializeObject() {
    try {
      Person person = new Person("Alice", 25);

      // Serialize the object
      FileOutputStream fileOut = new FileOutputStream("outputTests/person.txt");
      ObjectOutputStream out = new ObjectOutputStream(fileOut);
      out.writeObject(person);
      out.close();
      fileOut.close();

      System.out.println("Serialized data is saved in person.txt");
    } catch (IOException i) {
      i.printStackTrace();
    }
  }


  private static void deserializeObject() {
    try {
      // Deserialize the object
      FileInputStream fileIn = new FileInputStream("outputTests/person.txt");
      ObjectInputStream in = new ObjectInputStream(fileIn);
      Person person = (Person) in.readObject();
      in.close();
      fileIn.close();

      System.out.printf("Deserialized Person: Name = %s, Age = %d", person.getName(),
          person.getAge());
    } catch (IOException | ClassNotFoundException e) {
      e.printStackTrace();
    }

  }


}
