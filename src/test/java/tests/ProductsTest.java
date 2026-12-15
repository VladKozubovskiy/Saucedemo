package tests;

import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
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
        SoftAssertions softly = new SoftAssertions();
        softly.assertThat(PRODUCTS.getDisplayName()).isEqualTo(productsPage.getTitleText());
        loginPage.addToCart();
        softly.assertThat(productsPage.checkCounterColor()).isEqualTo("rgba(226, 35, 26, 1)");
        loginPage.onCartClick();
        softly.assertThat(loginPage.products()).isEqualTo("1");
        softly.assertThat(productsPage.getCartCounterValue())
                .as("Счетчик добавленных товаров в корзину работает некорректно").isEqualTo(1);
        softly.assertAll();
    }

    @Test
    @DisplayName("Добавление 3 товаров в корзину")
    @Severity(SeverityLevel.NORMAL)
    public void addTwoProductsToCart() throws InterruptedException {
        SoftAssertions softly = new SoftAssertions();
        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }
        softly.assertThat(productsPage.cartCounterIsVisible()).isTrue();
        softly.assertThat(productsPage.getCartCounterValue())
                .as("Счетчик добавленных товаров в корзину работает некорректно").isEqualTo(3);
        loginPage.onCartClick();
        softly.assertThat(cartPage.checkCheckoutButtonColor()).as("цвет кнопки Checkout не совпадает")
                .isEqualTo("rgba(61, 220, 145, 1)");
        assertTrue(cartPage.getProductsNames().equals(goodsList));
        assertTrue(cartPage.getProductsNames().contains("Sauce Labs Fleece Jacket"));
        softly.assertAll();
    }
}
