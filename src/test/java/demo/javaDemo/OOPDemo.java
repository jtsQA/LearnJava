package demo.javaDemo;

import lombok.Data;
import lombok.Getter;

//@formatter:off
/**
 * Demonstrates Object-Oriented Programming (OOP) concepts in Java.
 * Includes inheritance, encapsulation, polymorphism, and abstraction.
 * <p>
 * How: Use classes, interfaces, and inheritance.
 * When: For modular, maintainable, and reusable code.
 * Why: OOP helps manage complexity in large codebases.
 * When Not To: For very small scripts or performance-critical code.
 */
//@formatter:on
@Data
public class OOPDemo {

  // Encapsulation: private fields, public getters/setters
  private String name;
  private int age;

  /**
   * Default (empty) constructor. Demonstrates the use of this() to call another constructor in the
   * same class.
   */
  public OOPDemo() {
    this("Unknown", 0); // Calls the parameterized constructor
  }

  //@formatter:off
  /**
   * Parameterized constructor.
   * Demonstrates how to initialize fields and how super() can be used in subclasses.
   */
  //@formatter:on
  public OOPDemo(String name, int age) {
    this.name = name;
    this.age = age;
    instanceCount++; // Increment static counter for every new object
    System.out.println("New Age = " + getRandomAge());
  }


  private int getRandomAge() {
    return (int)(Math.random() * 100);
  }

  // Polymorphism: method overriding
  public String describe() {
    return name + " is " + age + " years old.";
  }

  // Inheritance example
  static class Student extends OOPDemo {

    @Getter
    private String major;

    /**
     * Student constructor using super() to call the parent constructor.
     */
    public Student(String name, int age, String major) {
      super(name, age); // Calls the parent (OOPDemo) constructor
      this.major = major;
      this.checkAge();
    }

    /**
     * Student constructor using this() to call another constructor in the same class.
     */
    public Student(String name, String major) {
      this(name, 18, major); // Default age is 18
    }

    public void checkAge() {
      if (this.getAge() < 18) {
        System.out.println(this.getName() + " is a minor.");
      } else {
        System.out.println(this.getName() + " is an adult.");
      }
    }

    @Override
    public String describe() {
      return super.describe() + " Major: " + major;
    }
  }

  //@formatter:off
  /**
   * Static variable example.
   * Shared by all instances of the class.
   * Real-world example: Counting how many objects have been created.
   * -- GETTER --
   * Static method example.
   * Can be called without creating an object.
   * Real-world example: Utility method to get the total number of objects created.
   */
  //@formatter:on
  @Getter
  private static int instanceCount = 0;

  /**
   * Demonstrates static vs non-static usage. Shows when to use static and when not to use it.
   */
  public static void staticDemo() {
    // Static variable: shared across all objects
    System.out.println("Total OOPDemo objects created: " + OOPDemo.getInstanceCount());

    // Static method: can be called without an object
    int count = OOPDemo.getInstanceCount();
    System.out.println("Static method call, count: " + count);

    // Non-static variable: unique to each object
    OOPDemo obj = new OOPDemo("Test", 1);
    System.out.println("Non-static variable (name): " + obj.getName());

    // static class: unique to each object
    Student stu1 = new Student("Student1", 22,"Physics");
    System.out.println("Static class (major): " + stu1.getName() + ", Major: " + stu1.getMajor());
  }

  /**
   * Demonstrates constructor chaining and usage of super() and this().
   */
  public static void main(String[] args) {
    // Using default constructor
    OOPDemo person1 = new OOPDemo();
    System.out.println(person1.describe());

    // Using parameterized constructor
    OOPDemo person2 = new OOPDemo("Alice", 30);
    System.out.println(person2.describe());

    // Using Student constructor with all parameters
    Student student1 = new Student("Bob", 15, "Computer Science");
    System.out.println(student1.describe());

    // Using Student constructor with this() chaining
    Student student2 = new Student("Charlie", "Mathematics");
    System.out.println(student2.describe());

    // Static demo
    staticDemo();
  }
}

/*
 * === Static in Java: How, When, Where, and Exceptions ===
 *
 * 1. How to use static:
 *    - Use 'static' for variables or methods that should be shared across all instances of a class.
 *    - Example: static int count; static void print();
 *
 * 2. When to use static:
 *    - When you want a value or method to be common to all objects (e.g., a counter, utility methods).
 *    - For constants: public static final double PI = 3.14;
 *    - For factory or helper methods: public static OOPDemo createDefault();
 *
 * 3. Where to use static:
 *    - In utility classes (e.g., Math, Collections).
 *    - For configuration or shared resources.
 *    - For main method: public static void main(String[] args)
 *
 * 4. When NOT to use static:
 *    - When the value or method depends on object state (instance variables).
 *    - For methods that need to access non-static fields or methods.
 *    - For polymorphic behavior (overriding is not possible with static methods).
 *
 * 5. Exceptions and caveats:
 *    - Static methods cannot access non-static (instance) variables or methods directly.
 *    - Static blocks can be used for static initialization, but are rarely needed in modern code.
 *    - Be careful with static variables in multi-threaded code (may need synchronization).
 *    - Static methods cannot be overridden, only hidden (not true polymorphism).
 *
 * Real-world example: Utility class for math operations (see Java's Math class).
 */
