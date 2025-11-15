package com.codesmith.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class AuthTokenManager {
    private static Map<String, String> accessTokens = new HashMap<>();
    private static String authUrl;

    static {
        authUrl = ConfigManager.get("api.authUrl");
    }

    /**
     * Get access token for a specific profile: "admin" or "user"
     */
    public static String getAccessToken(String profile) {
        if (!accessTokens.containsKey(profile)) {
            accessTokens.put(profile, fetchTokens(profile));
        }
        return accessTokens.get(profile);
    }

    private static String fetchTokens(String profile) {
        String loginResource = ConfigManager.get("api." + profile + ".loginResource");
        String updatedAuthUrl = authUrl + loginResource;
        String email = ConfigManager.get("api." + profile + ".email");
        String password = ConfigManager.get("api." + profile + ".password");

        // Create proper JSON payload
        JSONObject payload = new JSONObject();
        payload.put("email", email);
        payload.put("password", password);
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(payload.toString())
                .post(updatedAuthUrl);

        response.then().statusCode(200);
        return response.jsonPath().getString("auth.token");
    }
}
