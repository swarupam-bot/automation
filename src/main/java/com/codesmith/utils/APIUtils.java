
package com.codesmith.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class APIUtils {
    public static Response get(String endpoint, String profile) {
        String token = AuthTokenManager.getAccessToken(profile);
        Response response = RestAssured.given()
                .header("Authorization", "Bearer " + token)
                .get(endpoint);
        if (response.statusCode() == 401) {
            response = RestAssured.given()
                    .header("Authorization", "Bearer " + AuthTokenManager.getAccessToken(profile))
                    .get(endpoint);
        }
        return response;
    }

    public static Response post(String endpoint, Object body, String profile) {
        String token = AuthTokenManager.getAccessToken(profile);
        Response response = RestAssured.given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .body(body)
                .post(endpoint);
        if (response.statusCode() == 401) {
            response = RestAssured.given()
                    .header("Authorization", "Bearer " + AuthTokenManager.getAccessToken(profile))
                    .body(body)
                    .post(endpoint);
        }
        return response;
    }

    public static Response put(String endpoint, Object body, String profile) {
        String token = AuthTokenManager.getAccessToken(profile);
        Response response = RestAssured.given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .body(body)
                .put(endpoint);
        if (response.statusCode() == 401) {
            response = RestAssured.given()
                    .header("Authorization", "Bearer " + AuthTokenManager.getAccessToken(profile))
                    .body(body)
                    .put(endpoint);
        }
        return response;
    }

    public static Response patch(String endpoint, Object body, String profile) {
        String token = AuthTokenManager.getAccessToken(profile);
        Response response = RestAssured.given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .body(body)
                .patch(endpoint);
        if (response.statusCode() == 401) {
            response = RestAssured.given()
                    .header("Authorization", "Bearer " + AuthTokenManager.getAccessToken(profile))
                    .body(body)
                    .patch(endpoint);
        }
        return response;
    }

    public static Response delete(String endpoint, String profile) {
        String token = AuthTokenManager.getAccessToken(profile);
        Response response = RestAssured.given()
                .header("Authorization", "Bearer " + token)
                .delete(endpoint);
        if (response.statusCode() == 401) {
            response = RestAssured.given()
                    .header("Authorization", "Bearer " + AuthTokenManager.getAccessToken(profile))
                    .delete(endpoint);
        }
        return response;
    }
}
