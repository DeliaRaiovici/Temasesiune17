
package com.delia.hapifyme.hooks;

import com.codeborne.selenide.Configuration;
import io.cucumber.java.Before;
import io.cucumber.java.After;

import static com.codeborne.selenide.Selenide.*;

public class Hooks {
    @Before
    public void setUp() {
        Configuration.baseUrl = System.getProperty("baseUrl", "https://test.hapifyme.com");
        Configuration.browser = System.getProperty("browser", "chrome");
        Configuration.headless = Boolean.parseBoolean(System.getProperty("selenide.headless", "true"));
        Configuration.timeout = 8000; // ms
        open("/");
    }

    @After
    public void tearDown() {
        clearBrowserCookies();
        clearBrowserLocalStorage();
        closeWebDriver();
    }
}
