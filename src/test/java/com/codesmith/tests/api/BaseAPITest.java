package com.codesmith.tests.api;

import com.codesmith.utils.ConfigManager;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseAPITest {

    protected static String env;
    protected static String authUrl;
    protected static String coreUrl;
    protected static String shopUrl;

    @BeforeClass(alwaysRun = true)
    @Parameters({"env"})
    public void setUp(@Optional("dev") String environment) {
        // Pick environment, default to dev
        env = environment;
        ConfigManager.load(env);  // loads dev.properties if env not supplied

        // Read URLs from properties
        authUrl = ConfigManager.get("api.authUrl");
        coreUrl = ConfigManager.get("api.coreUrl");
        shopUrl = ConfigManager.get("api.shopUrl");
    }

    // Utility: get full endpoint by type
    protected String getEndpoint(String type, String path) {
        switch (type.toLowerCase()) {
            case "auth":
                return authUrl + path;
            case "core":
                return coreUrl + path;
            case "shop":
                return shopUrl + path;
            default:
                throw new IllegalArgumentException("Unknown API type: " + type);
        }
    }
}
