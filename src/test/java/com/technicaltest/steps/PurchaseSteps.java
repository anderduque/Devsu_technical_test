package com.technicaltest.steps;

import com.technicaltest.config.ConfigReader;
import com.technicaltest.drivers.DriverFactory;
import com.technicaltest.pages.CartPage;
import com.technicaltest.pages.CheckoutPage;
import com.technicaltest.pages.InventoryPage;
import com.technicaltest.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import static org.assertj.core.api.Assertions.assertThat;

public class PurchaseSteps {

    private final WebDriver driver = DriverFactory.getDriver();
    private final LoginPage loginPage = new LoginPage(driver);
    private final InventoryPage inventoryPage = new InventoryPage(driver);
    private final CartPage cartPage = new CartPage(driver);
    private final CheckoutPage checkoutPage = new CheckoutPage(driver);

    @Given("el usuario abre SauceDemo")
    public void openSauceDemo() {
        driver.get(ConfigReader.get("base.url"));
    }

    @When("inicia sesion con credenciales validas")
    public void loginWithValidCredentials() {
        loginPage.login(ConfigReader.get("standard.user"), ConfigReader.get("standard.password"));
    }

    @When("agrega los productos {string} y {string} al carrito")
    public void addProductsToCart(String firstProduct, String secondProduct) {
        inventoryPage.addProductToCart(firstProduct);
        inventoryPage.addProductToCart(secondProduct);
    }

    @When("visualiza el carrito de compras")
    public void openShoppingCart() {
        inventoryPage.openCart();
    }

    @When("completa el checkout con nombre {string}, apellido {string} y codigo postal {string}")
    public void completeCheckout(String firstName, String lastName, String postalCode) {
        cartPage.goToCheckout();
        checkoutPage.completeBuyerInformation(firstName, lastName, postalCode);
    }

    @When("finaliza la compra")
    public void finishPurchase() {
        checkoutPage.finishPurchase();
    }

    @Then("debe ver la confirmacion {string}")
    public void validateConfirmation(String expectedMessage) {
        assertThat(checkoutPage.confirmationMessage()).isEqualToIgnoringCase(expectedMessage);
    }
}
