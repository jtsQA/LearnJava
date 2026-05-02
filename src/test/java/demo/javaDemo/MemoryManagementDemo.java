package demo.javaDemo;

//@formatter:off
/**
 * Demonstrates Java memory management and garbage collection.
 * <p>
 * How: Understand heap, stack, references, and GC.
 * <p>
 * When: Always relevant, especially for large/long-running apps.
 * <p>
 * Why: Prevents memory leaks and optimizes performance.
 * <p>
 * When Not To: N/A (always important, but manual management is rare in Java).
 */
//@formatter:on
public class MemoryManagementDemo {

  static class LargeObject {

    private byte[] data = new byte[10_000_000]; // ~10MB
  }

  public static void main(String[] args) {
    System.out.println("Free memory before allocation: " + Runtime.getRuntime().freeMemory());
    LargeObject obj = new LargeObject();
    System.out.println("Free memory after allocation: " + Runtime.getRuntime().freeMemory());
    obj = null; // Remove reference
    System.gc(); // Suggest GC (not guaranteed)
    System.out.println("Free memory after GC: " + Runtime.getRuntime().freeMemory());
  }
}

