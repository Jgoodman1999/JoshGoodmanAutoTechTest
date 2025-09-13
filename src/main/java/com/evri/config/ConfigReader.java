package com.evri.config;

import org.json.JSONObject;
import org.json.JSONTokener;
import java.io.InputStream;

public class ConfigReader {
    private static JSONObject config;

    static {
        InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream("config.json");
        if (is == null) throw new RuntimeException("config.json not found on classpath. Expected at src/main/resources or src/test/resources.");
        config = new JSONObject(new JSONTokener(is));
    }

    public static String getString(String path) {
        String[] keys = path.split("\\.");
        JSONObject cur = config;
        for (int i = 0; i < keys.length - 1; i++) cur = cur.getJSONObject(keys[i]);
        return cur.getString(keys[keys.length - 1]);
    }

    public static int getInt(String path) {
        String[] keys = path.split("\\.");
        JSONObject cur = config;
        for (int i = 0; i < keys.length - 1; i++) cur = cur.getJSONObject(keys[i]);
        return cur.getInt(keys[keys.length - 1]);
    }

    public static boolean getBoolean(String path) {
        String[] keys = path.split("\\.");
        JSONObject cur = config;
        for (int i = 0; i < keys.length - 1; i++) cur = cur.getJSONObject(keys[i]);
        return cur.getBoolean(keys[keys.length - 1]);
    }
}
