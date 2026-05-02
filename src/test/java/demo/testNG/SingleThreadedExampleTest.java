package demo.testNG;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Demonstrates the use of TestNG's @Test(singleThreaded = true) feature.
 *
 * When @Test(singleThreaded = true) is applied at the class level, all test methods in this class
 * will be executed by the same thread, even if parallel execution is enabled in the TestNG suite.
 *
 * This is useful when test methods share mutable state or resources that are not thread-safe.
 *
 * Example scenario: Simulate a shared resource (a list) that is modified by multiple test methods.
 * If run in parallel without singleThreaded=true, the list could be corrupted or assertions could fail.
 * With singleThreaded=true, all test methods run sequentially in the same thread, ensuring safe access.
 */
@Test(singleThreaded = true)
public class SingleThreadedExampleTest {
    // Shared mutable resource
    private static final List<String> sharedList = Collections.synchronizedList(new ArrayList<>());

    @Test(priority = 1)
    public void testAddElement() {
        sharedList.add("A");
        System.out.println(Thread.currentThread().getName() + " - Added A");
        Assert.assertTrue(sharedList.contains("A"));
    }

    @Test(priority = 2)
    public void testAddAnotherElement() {
        sharedList.add("B");
        System.out.println(Thread.currentThread().getName() + " - Added B");
        Assert.assertTrue(sharedList.contains("B"));
    }

    @Test(priority = 3, retryAnalyzer = demo.testNG.TestNGSimpleListener.RetryAnalyzer.class)
    public void testListSize() {
        System.out.println(Thread.currentThread().getName() + " - Checking size");
        // Should be 2 if previous tests ran in the same thread and order
        Assert.assertEquals(sharedList.size(), 3, "Failing the test to demonstrate RetryAnalyzer");
    }

    @Test(priority = 4)
    public void testClearList() {
        sharedList.clear();
        System.out.println(Thread.currentThread().getName() + " - Cleared list");
        Assert.assertTrue(sharedList.isEmpty());
    }
}
