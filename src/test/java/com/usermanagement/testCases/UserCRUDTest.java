package com.usermanagement.testCases;

import com.usermanagement.base.BaseTest;
import com.usermanagement.pojo.SimpleUser;
import com.usermanagement.pojo.SimpleUser;
import com.usermanagement.routes.Routes;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class UserCRUDTest extends BaseTest {

    private static int createdUserId;

    // GET all users
    @Test(priority = 1)
    public void testGetAllUsers() {
        given()
                .spec(requestSpec)
        .when()
                .get(Routes.GET_ALL_USERS)
        .then()
                .spec(responseSpec)
                .statusCode(200)
                .body("users", not(empty()))
                .body("users[0].id", notNullValue())
                .extract()
                .as(SimpleUser.class);
    }

    // GET single user
    @Test(priority = 2)
    public void testGetUserById() {
        given()
                .spec(requestSpec)
                .pathParam("id", 1)
        .when()
                .get(Routes.GET_USER_BY_ID)
        .then()
                .spec(responseSpec)
                .statusCode(200)
                .body("id", equalTo(1))
                .body("firstName", notNullValue())
                .extract()
                .as(SimpleUser.class);
    }

    // POST - create user
    @Test(priority = 3)
    public void testCreateUser() {
        SimpleUser user = new SimpleUser("John", "Tester", "john@test.com", 30);

        SimpleUser response =
                given()
                        .spec(requestSpec)
                        .body(user)
                .when()
                        .post(Routes.CREATE_USER)
                .then()
                        .spec(responseSpec)
                        .statusCode(201)
                        .body("firstName", equalTo("John"))
                        .body("id", notNullValue())
                        .extract().response()
                        .as(SimpleUser.class);
        assertThat(response.getAge(), equalTo(user.getAge()));
        assertThat(response.getFirstName(), equalTo(user.getFirstName()));
        assertThat(response.getLastName(), equalTo(user.getLastName()));
        assertThat(response.getEmail(), equalTo(user.getEmail()));


    }

    // PUT - update user
    @Test(priority = 4)
    public void testUpdateUser() {
        SimpleUser updatedUser = new SimpleUser();
        updatedUser.setFirstName("UpdatedJohn");

        given()
                .spec(requestSpec)
                .pathParam("id", 1)
                .body(updatedUser)
        .when()
                .put(Routes.UPDATE_USER)
        .then()
                .spec(responseSpec)
                .statusCode(200)
                .body("firstName", equalTo("UpdatedJohn"));
    }

    // DELETE user
    @Test(priority = 5)
    public void testDeleteUser() {
        given()
                .spec(requestSpec)
                .pathParam("id", 1)
        .when()
                .delete(Routes.DELETE_USER)
        .then()
                .spec(responseSpec)
                .statusCode(200)
                .body("isDeleted", equalTo(true));
    }
}
