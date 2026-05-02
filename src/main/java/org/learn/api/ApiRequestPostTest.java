package org.learn.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Method;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
//import org.junit.jupiter.api.Test;
import io.restassured.specification.RequestSpecification;
import org.learn.concepts.EncodeDecode;
import org.testng.annotations.Test;
import org.utils.FilesHandler;
import org.json.JSONObject;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ApiRequestPostTest {

    @Test
    public void testPostRequest_01() {
        // Define base URI and path
        RestAssured.baseURI = "https://gorest.co.in/public/v2";
        String path = "/users";

        User user = new User("adam joan", "male", "adam.joan7@email.com", "active");

        String token = EncodeDecode.decodeData(FilesHandler.getConfigValue("token"));

        // Perform POST request and capture the response
        Response response = given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .body(user.toString())
                .when()
                .post(path)
                .then()
                .assertThat()

                // Validate response code
                .statusCode(201)

                // Validate response time
                .time(lessThan(9000L))

                // Validate response size
                .body("", not(empty()))

                // Validate response body
                .body("id", notNullValue())
                .body("name", equalTo(user.name()))
                .body("gender", equalTo(user.gender()))
                .body("email", equalTo(user.email()))
                .body("status", equalTo(user.status()))

                // Validate response headers
                .header("Content-Type", containsString("application/json"))

                // Validate response against schema
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath(System.getProperty("user.dir") + "src/main/java/org/schemas/response-schema-new-user.json"))
//                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema-new-user.json"))
                .extract().response();

        // Get response body as a string
        String responseBody = response.getBody().asString();
        System.out.println("Response Body: " + responseBody);

        // Get specific headers from the response
        String contentType = response.header("Content-Type");
        System.out.println("Content-Type: " + contentType);
    }

    @Test
    public void testPostRequest_02() {
        RestAssured.baseURI = "https://gorest.co.in/public/v2";
        RestAssured.basePath = "/users";

        User user = new User("amy joan", "female", "amy.joan23@email.com", "active");

        RestAssured.given()
            .header("Authorization", EncodeDecode.decodeData(FilesHandler.getConfigValue("token")))
            .contentType(ContentType.JSON)
            .body(user.toString())
            .when()
            .accept("application/json")
            .log().all() // Log request details
            .post();

        // Validate response code
        RestAssured.expect()
            .statusCode(201)
            .contentType(ContentType.JSON)
            .time(lessThan(9000L))
            .body(notNullValue())
            .body(JsonSchemaValidator.matchesJsonSchema(asJsonObject(user)));

    }


    public static String asJsonObject(Object obj) {
        try {
            return new JSONObject(obj).toString(4);
        } catch (Exception ex) {
            return obj.toString();
        }
    }


}

record User(String name, String gender, String email, String status) {

    @Override
    public String toString() {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.writeValueAsString(this);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializing User object to JSON", e);
        }
    }
}