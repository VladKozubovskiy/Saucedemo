package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import user.User;

public class LoginPage extends BasePage {
    private final By loginInput = By.cssSelector("#user-name");
    private final By passwordInput = By.id("password");
    private final By submitBtn = By.name("login-button");
    private final By error = By.cssSelector(DATA_TEST_PATTERN.formatted("error-button"));
    private final By errorText = By.tagName("h3");
    private final By addCart = By.name("add-to-cart-sauce-labs-backpack");
    private final By basket = By.cssSelector(".shopping_cart_link");
    private final By numberOfProducts = By.cssSelector(".cart_quantity");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открываем нужную страницу")
    public void open() {
        driver.get(BASE_URL);
    }

    @Step("Авторизовываемся под кредами:={user.email},{user.password}")
    public void login(User user) {
        driver.findElement(loginInput).sendKeys(user.getEmail());
        driver.findElement(passwordInput).sendKeys(user.getPassword());
        driver.findElement(submitBtn).click();
    }

    @Step("проверка отображения сообщения об ошибке")
    public boolean errorMsgVisible() {
        return driver.findElement(error).isDisplayed();
    }

    @Step("Получить текст сообщения об ошибке")
    public String getErrorMsgText() {
        return driver.findElement(errorText).getText();
    }

    @Step("Дорбавить товар в корзину")
    public void addToCart() {
        driver.findElement(addCart).click();
    }

    @Step("Перейти в корзину")
    public void onCartClick() {
        driver.findElement(basket).click();
    }

    @Step("Получить количество товаров в корзине")
    public String products() {
        return driver.findElement(numberOfProducts).getText();
    }
}
