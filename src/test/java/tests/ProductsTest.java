package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static enums.TitleNaming.PRODUCTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.withAdminPermission;
@Epic("Каталог товаров")
@Feature("Работа с товаррами")
@Owner("Kozubovskiy Vladislav @Krak")
@TmsLink("Saucedemo")
public class ProductsTest extends BaseTest {
    List<String> goodsList =
            List.of("Sauce Labs Bike Light",
                    "Sauce Labs Fleece Jacket",
                    "Test.allTheThings() T-Shirt (Red)");

    @BeforeEach
    public void loginUser() {
        loginPage.open();
        loginPage.login(withAdminPermission());
    }

    @Test
    @DisplayName("Добавление товара в корзину.")
    @Severity(SeverityLevel.CRITICAL)
    public void addToCart() {
        assertEquals(PRODUCTS.getDisplayName(), productsPage.getTitleText());
        loginPage.addToCart();
        assertEquals(productsPage.checkCounterColor(), "rgba(226, 35, 26, 1)");
        loginPage.onCartClick();
        assertEquals(loginPage.products(), "1");
        assertEquals(1, productsPage.getCartCounterValue(),
                "Счетчик добавленных товаров в корзину работает некорректно");
    }

    @Test
    @DisplayName("Добавление 3 товаров в корзину")
    @Severity(SeverityLevel.NORMAL)
    public void addTwoProductsToCart() throws InterruptedException {
        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }
        assertTrue(productsPage.cartCounterIsVisible());
        assertEquals(3, productsPage.getCartCounterValue(),
                "Счетчик добавленных товаров в корзину работает некорректно");
        loginPage.onCartClick();
        assertEquals("rgba(61, 220, 145, 1)", cartPage.checkCheckoutButtonColor(),
                "цвет кнопки Checkout не совпадает");
        assertTrue(cartPage.getProductsNames().equals(goodsList));
        assertTrue(cartPage.getProductsNames().contains("Sauce Labs Fleece Jacket"));
    }
}
