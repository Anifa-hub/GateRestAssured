package com.usermanagement.testCases;

import com.usermanagement.base.BaseTest;
import com.usermanagement.routes.Routes;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class SchemaValidationTest extends BaseTest {

    @Test
    public void testGetUserSchemaValidation() {
        given()
                .spec(requestSpec)
                .pathParam("id", 1)
        .when()
                .get(Routes.GET_USER_BY_ID)
        .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/getUserSchema.json"));

    }
}
