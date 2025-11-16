package com.learn.springsecurity.constant;

import java.util.Arrays;
import java.util.List;

public interface UriConstants {

    // List of public endpoints -- accessible without login/token
    public static final List<String> OPEN_API_ENDPOINTS = Arrays.asList(
            "/api/emp/testemp",
            "/api/auth/testauth",
            "/api/auth/login",
            // "/api/auth/register",
            "/api/auth/logout",
            "/swagger-ui/**",
            "/v3/api-docs"

//            "/api/users/register",
//            "/swagger-ui",
//            "/v3/api-docs",
//            "/v3/api-docs/**"

    );


    // List of secured endpoints -- accessible only with login/token
    public static final List<String> CLOSED_API_ENDPOINTS = Arrays.asList(
                "/api/emp/**"
//            "/api/emp/create",
//            "/api/emp/delete/{id}",
//            "/api/emp/edit",
//            "/api/emp/allEmp",
//            "/api/emp/updateEmailMobile",
//            "/api/emp/updateRole"

//            "/api/cart",
//            "/api/profile",
//            "/admin/**"
    );


}
