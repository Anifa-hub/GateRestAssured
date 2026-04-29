package com.usermanagement.routes;

public class Routes {
    // Users endpoints
    public static final String GET_ALL_USERS    = "/users";
    public static final String GET_USER_BY_ID   = "/users/{id}";
    public static final String CREATE_USER      = "/users/add";
    public static final String UPDATE_USER      = "/users/{id}";
    public static final String DELETE_USER      = "/users/{id}";

    // Postman Echo endpoints
    public static final String UPLOAD_FILE      = "/post";
    public static final String FORM_ENCODED     = "/post";
}
