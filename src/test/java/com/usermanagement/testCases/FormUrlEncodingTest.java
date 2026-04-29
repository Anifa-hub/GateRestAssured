package com.usermanagement.testCases;

import com.usermanagement.base.BaseTest;
import com.usermanagement.routes.Routes;
import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.config.EncoderConfig.encoderConfig;
import static org.hamcrest.Matchers.*;

public class FormUrlEncodingTest extends BaseTest {

    @Test
    public void testFormUrlEncoding() {
        given()
                .spec(echoRequestSpec)
                .config(RestAssured.config().encoderConfig(encoderConfig().defaultContentCharset("UTF-8")))
                .formParam("username", "testuser")
                .formParam("email",    "test@example.com")
                .formParam("role",     "admin")
        .when()
                .post(Routes.FORM_ENCODED) // Ensure this is https://postman-echo.com/post
        .then()
                .statusCode(200)
                .body("form.username", equalTo("testuser"))
                .body("form.email",    equalTo("test@example.com"));
    }
}
