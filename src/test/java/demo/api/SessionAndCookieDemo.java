package demo.api;

import io.restassured.RestAssured;
import io.restassured.http.Cookie;
import io.restassured.http.Cookies;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

/**
 * SessionAndCookieDemo demonstrates how to manage cookies and sessions in API testing.
 * <p>
 * When to use: When APIs require session management (e.g., login flows, stateful APIs). When not to
 * use: For stateless APIs or when cookies are not used for authentication.
 */
// @Slf4j
public class SessionAndCookieDemo {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(SessionAndCookieDemo.class);

    static {
        RestAssured.baseURI = "https://httpbin.org";
    }

    public static void main(String[] args) {
        // Get cookies from a response
        Response response = given()
                .when()
                .get("/cookies/set?sessioncookie=abc123");
        Cookies cookies = response.getDetailedCookies();
        log.info("Cookies after set: {}", cookies);

        // Use cookies in a subsequent request
        Response cookieResponse = given()
                .cookies(cookies)
                .when()
                .get("/cookies");
        log.info("Cookies in subsequent request: {}", cookieResponse.asString());

        // Manually add a cookie
        Response manualCookieResponse = given()
                .cookie("manual_cookie", "value123")
                .when()
                .get("/cookies");
        log.info("Manual Cookie Response: {}", manualCookieResponse.asString());
    }

    @DataProvider(name = "invalidCookies")
    public Object[][] invalidCookies() {
        return new Object[][]{
                {""},
                {"invalid_cookie"},
                {"sessioncookie=wrongvalue"}
        };
    }

    /**
     * Parameterized test for negative/edge cases with cookies using TestNG.
     * Demonstrates error handling when using invalid or missing cookies.
     */
    @Test(dataProvider = "invalidCookies")
    public void testInvalidOrMissingCookies(String cookieValue) {
        try {
            Response response = given()
                    .cookie("sessioncookie", cookieValue)
                    .when()
                    .get("/cookies");
            // Expecting the sessioncookie to not match the valid one set previously
            if (response.asString().contains("abc123")) {
                log.error("Negative test failed: Invalid cookie '{}' unexpectedly matched valid session.", cookieValue);
            } else {
                log.info("Negative test passed: Invalid or missing cookie '{}' did not match valid session.", cookieValue);
            }
        } catch (Exception e) {
            log.error("Exception during negative cookie test for '{}': {}", cookieValue, e.getMessage());
        }
    }

    /**
     * Test for error handling when no cookies are sent (edge case).
     */
    @Test
    public void testNoCookiesSent() {
        try {
            Response response = given()
                    .when()
                    .get("/cookies");
            log.info("No cookies sent. Response: {}", response.asString());
        } catch (Exception e) {
            log.error("Exception when no cookies sent: {}", e.getMessage());
        }
    }
}
