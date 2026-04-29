package com.usermanagement.filters;

import com.usermanagement.base.BaseTest;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoggingFilter implements Filter {

    @Override
    public Response filter(
            FilterableRequestSpecification requestSpec,
            FilterableResponseSpecification responseSpec,
            FilterContext ctx) {

        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        System.out.println("[" + timestamp + "] REQUEST:");
        System.out.println("Method : " + requestSpec.getMethod());
        System.out.println("URI    : " + requestSpec.getURI());
        System.out.println("Body   : " + requestSpec.getBody());

        // Actually send the request
        Response response = ctx.next(requestSpec, responseSpec);

        System.out.println("\n[" + timestamp + "] RESPONSE:");
        System.out.println("Status : " + response.getStatusCode());
        System.out.println("Time   : " + response.getTime() + "ms");
        System.out.println("Body   : " + response.getBody().asPrettyString());


        return response;
    }
}
