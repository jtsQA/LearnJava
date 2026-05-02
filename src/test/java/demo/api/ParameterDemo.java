package demo.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

/**
 * ParameterDemo demonstrates how to use headers, query parameters, and path parameters in API
 * requests.
 * <p>
 * When to use: When APIs require dynamic input or custom headers. When not to use: Avoid
 * unnecessary headers or params to keep requests simple.
 */
// @Slf4j
public class ParameterDemo {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(ParameterDemo.class);

    static {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    public static void main(String[] args) {
        // Using headers
        Response headerResponse = given()
                .header("Custom-Header", "value")
                .when()
                .get("/posts/1");
        log.info("Header Response: {}", headerResponse.getStatusCode());

        // Using query parameters
        Response queryResponse = given()
                .queryParam("userId", 1)
                .when()
                .get("/posts");
        log.info("Query Param Response: {}", queryResponse.asString());

        // Using path parameters
        Response pathResponse = given()
                .pathParam("id", 1)
                .when()
                .get("/posts/{id}");
        log.info("Path Param Response: {}", pathResponse.asString());



    }

    @DataProvider(name = "invalidUserIds")
    public Object[][] invalidUserIds() {
        return new Object[][]{
                {-1}, {0}, {9999}
        };
    }

    /**
     * Parameterized test for negative testing with invalid query parameters using TestNG.
     * Demonstrates error handling for unexpected or missing query params.
     */
    @Test(dataProvider = "invalidUserIds", groups = {"negative", "regression"}, retryAnalyzer = RetryAnalyzer.class)
    public void testInvalidQueryParams(int userId) {
        try {
            Response response = given()
                    .queryParam("userId", userId)
                    .when()
                    .get("/posts");
            if (response.jsonPath().getList("id").isEmpty()) {
                log.info("Negative test passed for queryParam userId={}: No results as expected", userId);
            } else {
                log.error("Negative test failed for queryParam userId={}: Unexpected results returned", userId);
            }
        } catch (Exception e) {
            log.error("Exception during negative query param test for userId {}: {}", userId, e.getMessage());
        }
    }

    /**
     * Test for error handling with missing required headers using TestNG.
     */
    @Test(groups = {"negative", "smoke"}, retryAnalyzer = RetryAnalyzer.class)
    public void testMissingHeader() {
        try {
            Response response = given()
                    .when()
                    .get("/posts/1");
            if (response.getStatusCode() == 200) {
                log.info("Test passed: No required header needed for /posts/1");
            } else {
                log.error("Test failed: Unexpected status code {} for missing header", response.getStatusCode());
            }
        } catch (Exception e) {
            log.error("Exception during missing header test: {}", e.getMessage());
        }
    }
}
