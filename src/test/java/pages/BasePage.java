package pages;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.openqa.selenium.WebDriver;
import utils.PropertyReader;

@AllArgsConstructor
@Getter
public abstract class BasePage {
    public static final String BASE_URL = PropertyReader.getProperty("Saucedemo.url");
    WebDriver driver;
    public static final String DATA_TEST_PATTERN = "[data-test='%s']";
}
