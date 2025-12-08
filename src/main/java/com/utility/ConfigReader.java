package com.utility;

import java.io.FileInputStream;
import java.util.Properties;
/**
 * Author: Ashish
 * Date: 08/12/25
 * Description: TODO
 */
public class ConfigReader {

        private static Properties prop;

        public static Properties initProperties() {
            try {
                FileInputStream fis = new FileInputStream("config/config.properties");
                prop = new Properties();
                prop.load(fis);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return prop;
        }

        public static String get(String key) {
            return prop.getProperty(key);
        }
}
