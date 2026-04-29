package com.usermanagement.base;
import com.usermanagement.filters.LoggingFilter;
import com.usermanagement.utilities.Utils;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class BaseTest {
    protected RequestSpecification requestSpec;
    protected RequestSpecification echoRequestSpec;
    protected ResponseSpecification responseSpec;

    public static Properties properties;

    @BeforeClass
    public void setup() throws IOException {
        properties = Utils.loadProperties("src/test/resources/config.properties");

        // Build request specification for dummyjson
        requestSpec = new RequestSpecBuilder()
                .setBaseUri(properties.getProperty("base.url"))
                .setContentType(ContentType.JSON)
                .addFilter(new LoggingFilter())
                .log(LogDetail.ALL)
                .build();

        // Build request specification for postman-echo
        echoRequestSpec = new RequestSpecBuilder()
                .setBaseUri(properties.getProperty("postman.echo.url"))
                .addFilter(new LoggingFilter())
                .log(LogDetail.ALL)
                .build();

        // Build response specification (shared validations)
        responseSpec = new ResponseSpecBuilder()
                .expectResponseTime(
                        org.hamcrest.Matchers.lessThan(5000L),
                        java.util.concurrent.TimeUnit.MILLISECONDS
                )
                .build();
    }
}
