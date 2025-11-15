
package com.codesmith.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {
    private static final Properties props = new Properties();

    public static void load(String env) {
        String file = (env == null || env.isEmpty()) ? "config/staging.properties" : "config/" + env + ".properties";
        try (FileInputStream fis = new FileInputStream(file)) {
            props.load(fis);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String get(String key) {
        return props.getProperty(key);
    }

    public static String get(String key, String def) {
        return props.getProperty(key, def);
    }
}
