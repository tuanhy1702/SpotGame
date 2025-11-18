package com.example.server;

import java.io.InputStream;
import java.util.Properties;

public class ServerProperties {
    public static Properties load() {
        Properties props = new Properties();
        try (InputStream in = ServerProperties.class.getClassLoader().getResourceAsStream("server-config.properties")) {
            if (in != null) {
                props.load(in);
            }
        } catch (Exception e) {
            System.err.println("Failed to load server-config.properties: " + e.getMessage());
        }
        return props;
    }
}
