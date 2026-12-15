package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {
    private final By title = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By cartCountLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-badge"));
    private static final String ADD_TO_CART =
            "//*[text()='%s']//ancestor::div[@class='inventory_item']//child::button[text()='Add to cart']";

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверка отображения заголовка ")
    public boolean pageTitleVisible() {
        return driver.findElement(title).isDisplayed();
    }

    @Step("Получить текст заголовка")
    public String getTitleText() {
        return driver.findElement(title).getText();
    }

    @Step("Получить текущий URL страницы")
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    @Step("Получить цвет счетчика корзины")
    public String checkCounterColor() {
        return driver.findElement(cartCountLocator).getCssValue("background-color");
    }

    @Step("Получить количество товаров на счетчике корзины")
    public int getCartCounterValue() {
        return Integer.parseInt(driver.findElement(cartCountLocator).getText());
    }

    @Step("Добавить товар '{goodsName}' в корзину")
    public void addProductToCart(String goodsName) {
        By addToCartButton = By.xpath(ADD_TO_CART.formatted(goodsName));
        driver.findElement(addToCartButton).click();
    }

    @Step("Проверить отображение счетчика корзины")
    public boolean cartCounterIsVisible() {
        return driver.findElement(cartCountLocator).isDisplayed();
    }
}
