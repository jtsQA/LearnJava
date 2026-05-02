package demo.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * RestAssuredSetupDemo demonstrates how to configure RestAssured for API testing.
 *
 * How: Set base URI, base path, and default headers for all requests.
 * When: Use this setup in a test base class or before all tests to avoid repetition.
 * Why: Ensures consistency and reduces boilerplate in your API tests.
 * When NOT to use: For quick, one-off scripts or when each test needs a different config.
 */
// @Slf4j
public class RestAssuredSetupDemo {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(RestAssuredSetupDemo.class);

    public static void main(String[] args) {
        // Set the base URI for all requests (recommended for all API test suites)
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        // Optionally, set a base path if all endpoints share a common path
        RestAssured.basePath = "/posts";

        // Create a reusable request specification for common headers, cookies, etc.
        RequestSpecification request = RestAssured.given();
        request.header("Content-Type", "application/json");

        // Example: Use the request spec to make a GET request
        // (In real tests, use this spec in your test methods)
        Response response = request.get();
        log.info("Sample GET Response: {}", response.getStatusLine());

        // Print config for demonstration
        log.info("Base URI: {}", RestAssured.baseURI);
        log.info("Base Path: {}", RestAssured.basePath);
        log.info("Default Content-Type: application/json");
    }
}
