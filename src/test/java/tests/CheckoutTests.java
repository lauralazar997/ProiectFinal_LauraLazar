package tests;

import base.BaseTest;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class CheckoutTests extends BaseTest {

    LoginPage loginPage;
    InventoryPage inventoryPage;
    CartPage cartPage;
    CheckoutPage checkoutPage;


    //Step 1 - Navigheaza la LoginPage
    //Step 2 - Introdu un username si o parola valida
    //Step 3 - Pe inventory page, selecteaza Add to cart pentru produsul Sauce Labs Backpack
    //Step 4 - Verifica daca produsul a fost adaugat in cos si eticheta apare pe cosul de cumparaturi
    //Step 5 - Deschide cosul de cumparaturi
    //Step 6 - Apasa butonul de Checkout
    //Step 7 - Completeaza campurile first name, last name si postal code
    //Step 8 - Selecteaza butonul Continue
    //Step 9 - Selecteaza butonul Finish
    //Step 10 - Verifica daca s-a afisat mesajul "Thank you for your order!" si checkout s-a realizat cu succes
    @Test
    @Feature("Checkout")
    @Severity(SeverityLevel.CRITICAL)
    public void completeCheckoutTest() {

        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);

        loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));

        inventoryPage.addBackpackToCart();
        inventoryPage.openCart();

        cartPage.clickCheckout();

        checkoutPage.completeCheckout("Laura", "Lazar", "10101");

        Assert.assertEquals(checkoutPage.getConfirmationMessage(), "Thank you for your order!");
    }
}