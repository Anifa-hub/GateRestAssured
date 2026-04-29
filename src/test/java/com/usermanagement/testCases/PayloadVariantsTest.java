package com.usermanagement.testCases;

import com.usermanagement.base.BaseTest;
import com.usermanagement.pojo.SimpleUser;
import com.usermanagement.routes.Routes;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PayloadVariantsTest extends BaseTest {

    // Approach 1: HashMap
    @Test(priority = 1)
    public void testCreateUserWithHashMap() {
        HashMap<String, Object> body = new HashMap<>();
        body.put("firstName", "Alice");
        body.put("lastName",  "Smith");
        body.put("email",     "alice@test.com");
        body.put("age",       25);

        given()
                .spec(requestSpec)
                .body(body)
        .when()
                .post(Routes.CREATE_USER)
        .then()
                .statusCode(201)
                .body("firstName", equalTo("Alice"));
    }

    // Approach 2: Raw JSON String
    @Test(priority = 2)
    public void testCreateUserWithRawJson() {
        String rawJson = "{"
                + "\"firstName\": \"Bob\","
                + "\"lastName\": \"Jones\","
                + "\"email\": \"bob@test.com\","
                + "\"age\": 28"
                + "}";

        given()
                .spec(requestSpec)
                .body(rawJson)
        .when()
                .post(Routes.CREATE_USER)
        .then()
                .statusCode(201)
                .body("firstName", equalTo("Bob"));
    }

    // Approach 3: POJO
    @Test(priority = 3)
    public void testCreateUserWithPOJO() {
        SimpleUser user = new SimpleUser ("Carol", "White", "carol@test.com", 32);

        given()
                .spec(requestSpec)
                .body(user)
        .when()
                .post(Routes.CREATE_USER)
        .then()
                .statusCode(201)
                .body("firstName", equalTo("Carol"));
    }
}
