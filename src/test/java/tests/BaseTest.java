package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;
import utils.AllureScreenshotExtension;

import java.time.Duration;

@ExtendWith(AllureScreenshotExtension.class)
public class BaseTest {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    protected LoginPage loginPage;
    protected ProductsPage productsPage;
    protected CartPage cartPage;

    @BeforeEach
    public void setUp() {

        EdgeOptions options = new EdgeOptions();
        options.addArguments("Start-maximized");
        options.addArguments("headless");
        options.addArguments("incognito");
        WebDriver driver = new EdgeDriver(options);
        DRIVER.set(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);
    }

    public WebDriver getDriver() {
        return DRIVER.get();
    }

    @AfterEach
    public void setQuit() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}
