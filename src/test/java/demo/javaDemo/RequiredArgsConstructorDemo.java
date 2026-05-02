package demo.javaDemo;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

/**
 * Lombok Constructor Annotations Explained (Beginner Friendly)
 *
 * Lombok helps reduce boilerplate code in Java by automatically generating constructors.
 * The three most common annotations for constructors are:
 *
 * 1. @NoArgsConstructor
 *    - Generates a no-argument constructor (e.g., new Product()).
 *    - Useful for frameworks (like JPA, Hibernate, Jackson) that require a default constructor.
 *    - Does NOT initialize final fields (unless they have default values).
 *
 * 2. @AllArgsConstructor
 *    - Generates a constructor with one parameter for every field in the class (e.g., new Product(name, price)).
 *    - Useful for quickly creating objects with all fields set.
 *    - If you add/remove fields, the constructor updates automatically.
 *
 * 3. @RequiredArgsConstructor
 *    - Generates a constructor for all final fields and fields marked with @NonNull.
 *    - Ensures that required fields are always initialized.
 *    - Fields that are not final or not @NonNull are not included in the constructor.
 *    - Great for immutable or partially immutable classes.
 *
 * === When to Use Each ===
 * - Use @NoArgsConstructor when you need a default constructor (for frameworks, serialization, etc.).
 * - Use @AllArgsConstructor when you want to quickly create objects with all fields set.
 * - Use @RequiredArgsConstructor when you want to enforce initialization of only required fields (final/@NonNull).
 *
 * === When NOT to Use ===
 * - If you need custom logic in your constructor, write your own constructor.
 * - If you want to initialize all fields, but some are not final/@NonNull, use @AllArgsConstructor.
 * - If you need only a default constructor, use @NoArgsConstructor.
 *
 * === Real-World Examples ===
 * - DTOs (Data Transfer Objects): Often use @AllArgsConstructor for easy object creation.
 * - Entities (JPA/Hibernate): Often require @NoArgsConstructor for reflection.
 * - Services/Immutable classes: Use @RequiredArgsConstructor to enforce required dependencies.
 *
 * === Example Usage Below ===
 */
public class RequiredArgsConstructorDemo {

  /**
   * Example 1: Only final fields
   * Lombok generates a constructor for all final fields.
   * Real-world: User must have username and age at creation.
   *
   * Generated constructor:
   *   User(String username, int age)
   */
  @RequiredArgsConstructor
  static class User {
    private final String username;
    private final int age;
    private String address; // Not included in constructor
  }

  /**
   * Example 2: @NonNull fields (not final)
   * Lombok generates a constructor for all @NonNull fields.
   * Real-world: Product must have a name, price is optional.
   *
   * @NoArgsConstructor: Allows frameworks to create Product with no arguments.
   * @AllArgsConstructor: Allows creating Product with all fields set.
   * @RequiredArgsConstructor: Ensures name is always set.
   *
   * Generated constructors:
   *   Product() // no-arg
   *   Product(String name) // required-arg
   *   Product(String name, double price) // all-arg
   */
  @RequiredArgsConstructor
  @NoArgsConstructor // Generates a no-argument constructor
  @AllArgsConstructor // Generates a constructor for all fields
  static class Product {
    @NonNull private String name;
    private double price;
  }

  /**
   * Example 3: Both final and @NonNull fields
   * Lombok generates a constructor for both.
   * Real-world: Order must have id and customer, status is optional.
   *
   * @NoArgsConstructor: For frameworks.
   * @AllArgsConstructor: For full object creation.
   * @RequiredArgsConstructor: For required fields only.
   *
   * Generated constructors:
   *   Order() // no-arg
   *   Order(int id, String customer) // required-arg
   *   Order(int id, String customer, String status) // all-arg
   */
  @RequiredArgsConstructor
  @NoArgsConstructor(force = true)
  @AllArgsConstructor
  static class Order {
    private final int id;
    @NonNull private String customer;
    private String status;
  }

  /**
   * Example 4: When NOT to use Lombok constructors
   * If you need custom logic, write your own constructor.
   * Real-world: You want to set a default value or perform validation.
   */
  static class Custom {
    private String data;
    public Custom() {
      this.data = "default";
    }
  }

  public static void main(String[] args) {
    // Example 1: RequiredArgsConstructor
    User user = new User("alice", 30);
    System.out.println("User: " + user.username + ", age: " + user.age);

    // Example 2: All Lombok constructor types
    Product product1 = new Product("Laptop"); // RequiredArgsConstructor
    Product product2 = new Product(); // NoArgsConstructor
    Product product3 = new Product("Phone", 999.99); // AllArgsConstructor
    System.out.println("Product1: " + product1.name);
    System.out.println("Product2: " + product2.name + ", price: " + product2.price);
    System.out.println("Product3: " + product3.name + ", price: " + product3.price);

    // Example 3: All Lombok constructor types
    Order order1 = new Order(101, "Bob"); // RequiredArgsConstructor
    Order order2 = new Order(); // NoArgsConstructor
    Order order3 = new Order(202, "Alice", "Shipped"); // AllArgsConstructor
    System.out.println("Order1: id=" + order1.id + ", customer=" + order1.customer);
    System.out.println("Order2: id=" + order2.id + ", customer=" + order2.customer + ", status=" + order2.status);
    System.out.println("Order3: id=" + order3.id + ", customer=" + order3.customer + ", status=" + order3.status);

    // Example 4: Custom constructor
    Custom custom = new Custom();
    System.out.println("Custom: " + custom.data);
  }
}
