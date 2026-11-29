package pages;

import org.openqa.selenium.WebDriver;

public abstract class BasePage {
    public static final String BASE_URL = "https://www.saucedemo.com/";
    WebDriver driver;
public static final String DATA_TEST_PATTERN="[data-test='%s']";
    public BasePage(WebDriver driver) {
        this.driver = driver;
    }
}
