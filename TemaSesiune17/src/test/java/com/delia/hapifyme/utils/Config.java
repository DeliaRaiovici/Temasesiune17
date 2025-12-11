
package com.delia.hapifyme.utils;

public class Config {
    public static String baseUrl() { return System.getProperty("baseUrl", "https://test.hapifyme.com"); }
    public static String browser() { return System.getProperty("browser", "chrome"); } // Chrome implicit
    public static boolean headless() { return Boolean.parseBoolean(System.getProperty("selenide.headless", "true")); }
    public static String loginUser() { return System.getProperty("loginUser", "raiovici.delia@gmail.com"); }
    public static String loginPass() { return System.getProperty("loginPass", "Shinymango!6"); }
}
