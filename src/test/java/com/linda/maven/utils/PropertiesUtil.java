package com.linda.maven.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertiesUtil {

    static Properties prop;

    static {

        try {
            String path = System.getProperty("user.dir")
                    + "/src/test/resources/config.properties";
            FileInputStream fis = new FileInputStream(path);
            prop = new Properties();
            prop.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }

}
