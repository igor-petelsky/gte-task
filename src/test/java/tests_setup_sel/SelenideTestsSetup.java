package tests_setup_sel;

import com.codeborne.selenide.Selenide;
import configs.SelenideConfig;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import static com.codeborne.selenide.Selenide.open;

public class SelenideTestsSetup {

    private final String defaultUrl = "https://rozetka.com.ua/";

    @BeforeSuite
    public void beforeSuiteSetup() {
        SelenideConfig.setup();
    }

    @BeforeMethod
    public void beforeMethodSetup() {
        open(defaultUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethodSetup() {
        Selenide.closeWebDriver();
    }
}
