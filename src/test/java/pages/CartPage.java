package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {
    private final By checkoutButton = By.cssSelector(DATA_TEST_PATTERN.formatted("checkout"));
    private final By inventoryItemName = By.cssSelector(".inventory_item_name");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @Step("Получить список названий товаров в корзине")
    public ArrayList<String> getProductsNames() {
        List<WebElement> allProducts = driver.findElements(inventoryItemName);

        ArrayList<String> names = new ArrayList<>();
        for (WebElement product : allProducts) {
            String productName = product.getText();
            names.add(productName);
        }
        return names;
    }

    @Step("Получить цвет кнопки 'Checkout'")
    public String checkCheckoutButtonColor() {
        return driver.findElement(checkoutButton).getCssValue("background-color");
    }
}
