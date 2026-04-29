package com.usermanagement.testCases;

import com.usermanagement.base.BaseTest;
import com.usermanagement.routes.Routes;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class FileUploadTest extends BaseTest {

    @Test
    public void testFileUpload() {
        File file = new File("src/test/resources/testfile.txt");

        if (!file.exists()) {
            throw new RuntimeException("File not found at: " + file.getAbsolutePath());
        }

        given()
                .spec(echoRequestSpec)
                .multiPart("file", file, "text/plain")
                .multiPart("description", "Test upload file")
        .when()
                .post(Routes.UPLOAD_FILE)
        .then()
                .statusCode(200)
                .body("files", notNullValue());
    }
}
