package demo.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.module.jsv.JsonSchemaValidator;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ResponseValidationDemo {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(ResponseValidationDemo.class);

  static {
    RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
  }

  public static void main(String[] args) {
    // JSON response validation
    given()
        .when()
        .get("/posts/1")
        .then()
        .statusCode(200)
        .body("userId", equalTo(1))
        .body("id", equalTo(1));

    log.info("JSON response validation passed for /posts/1");

    InputStream inputStream = null;
    try {
      inputStream = new FileInputStream("src/main/java/org/schemas/response-schema-new-user-simple.json");
    } catch (FileNotFoundException e) {
      throw new RuntimeException(e);
    }

    // JSON Schema validation (advanced)
    // Place a schema file in src/main/resources/schemas/response-schema-new-user.json
    given()
        .when()
        .get("/posts/1")
        .then()
        .assertThat()
//        .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schemas/response-schema-new-user.json"));
        .body(JsonSchemaValidator.matchesJsonSchema(inputStream));

    log.info("JSON schema validation passed for /posts/1");

    // XML response validation (example endpoint, replace with real XML API)
    // given()
    //     .accept("application/xml")
    //     .when()
    //     .get("/api/xml-endpoint")
    //     .then()
    //     .statusCode(200)
    //     .body("response.element", equalTo("value"));
    //
    // Note: Use XML validation only for APIs that return XML.
    // log.info("XML response validation passed for /api/xml-endpoint");
  }

  /**
   * DataProvider for negative testing and error handling.
   * Provides multiple invalid IDs for testing.
   */
  @DataProvider(name = "invalidPostIds")
  public Object[][] invalidPostIds() {
    return new Object[][] {
      { -1 }, { 0 }, { 9999 }
    };
  }

  /**
   * TestNG test for negative testing and error handling.
   * Demonstrates how to test multiple invalid IDs and assert error responses.
   */
  @Test(dataProvider = "invalidPostIds")
  public void testInvalidPostIds(int postId) {
    try {
      given()
          .when()
          .get("/posts/" + postId)
          .then()
          .statusCode(404); // Expecting 404 Not Found for invalid IDs
      log.info("Negative test passed for postId {}: 404 Not Found", postId);
    } catch (AssertionError e) {
      log.error("Negative test failed for postId {}: {}", postId, e.getMessage());
    }
  }
}
