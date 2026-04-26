package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop = new Properties();

    static {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            prop.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("❌ config.properties file not found or cannot be loaded");
        }
    }

    // ✅ Recommended method (industry standard)
    public static String getProperty(String key) {
        return prop.getProperty(key);
    }

    // ✅ Optional compatibility method (so old code works)
    public static String get(String key) {
        return getProperty(key);
    }
}