package configs;

import com.codeborne.selenide.Configuration;

public class SelenideConfig {

    public static void setup() {
        Configuration.browser = "chrome";
        Configuration.timeout = 15000;
        Configuration.pageLoadTimeout = 20000;
    }
}
