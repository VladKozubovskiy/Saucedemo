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
    public WebDriver driver;
    LoginPage loginPage;
    ProductsPage productsPage;
    CartPage cartPage;

    @BeforeEach
    public void setUp() {

        EdgeOptions options = new EdgeOptions();
        options.addArguments("Start-maximized");
        options.addArguments("headless");
        options.addArguments("incognito");
        driver = new EdgeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);
    }

    @AfterEach
    public void setQuit() {

        driver.quit();
    }
}
