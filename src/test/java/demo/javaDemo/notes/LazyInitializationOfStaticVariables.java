package demo.javaDemo.notes;

//@formatter:off
/**
 * Lazy initialization of static variables means delaying the initialization of a static variable until it's first accessed, rather than at the time the class is loaded.
 * This approach can improve startup time and resource utilization by avoiding unnecessary computations or object creation if the variable is never actually needed.
 *
 * Here's a breakdown:
 * - Static Variables: They are associated with the class itself, not with any specific instance of the class. They are created when the class is loaded into memory.
 * - Lazy Initialization: Instead of initializing the static variable when the class is loaded, lazy initialization waits until the first time the variable is accessed
 *    (e.g., when a method that uses the static variable is called).
 *
 * Benefits:
 * - Improved Startup Time: By delaying initialization, the application can start up faster, especially if the initialization process is resource-intensive.
 * - Resource Optimization: If the static variable is never used, the resources that would have been used to initialize it are saved.
 *
 * Implementation:
 * Lazy initialization is often implemented using a pattern where the static variable is initially null (or another default value) and
 * an accessor method (e.g., a getter) checks if the variable is initialized before returning it.
 * If it's not initialized, the accessor method creates the object, initializes the static variable, and then returns the object.
 *
 * Thread Safety:
 * In multi-threaded environments, lazy initialization of static variables needs to be handled carefully to avoid race conditions.
 * Synchronization mechanisms (like locks) might be necessary to ensure that only one thread initializes the variable.
 * */
//@formatter:on

public class LazyInitializationOfStaticVariables {

  private static volatile MyExpensiveResource resource; // volatile for thread safety

  public static MyExpensiveResource getResource() {
    if (resource == null) { // Check if initialized
      synchronized (LazyInitializationOfStaticVariables.class) { // Synchronize to prevent race conditions
        if (resource == null) { // Double-check locking
          resource = new MyExpensiveResource(); // Initialize
        }
      }
    }
    return resource;
  }

  public static class MyExpensiveResource {

    // Simulate an expensive resource
    public MyExpensiveResource() {
      // Initialization logic here
      System.out.println("Expensive resource initialized.");
    }
  }
}
