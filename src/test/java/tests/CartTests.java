package tests;

import base.BaseTest;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utilities.ConfigReader;

public class CartTests extends BaseTest {

    LoginPage loginPage;
    InventoryPage inventoryPage;

    //Step 1 - Navigheaza la LoginPage
    //Step 2 - Introdu un username si o parola valida
    //Step 3 - Pe inventory page, selecteaza Add to cart pentru produsul Sauce Labs Backpack
    //Step 4 - Verifica daca produsul a fost adaugat in cos si eticheta apare pe cosul de cumparaturi

    @Test
    @Feature("Cart")
    @Severity(SeverityLevel.NORMAL)
    public void addProductToCartTest() {

        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);

        loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));

        inventoryPage.addBackpackToCart();

        Assert.assertEquals(inventoryPage.getCartBadgeText(), "1");
    }


    //Step 1 - Navigheaza la LoginPage
    //Step 2 - Introdu un username si o parola valida
    //Step 3 - Pe inventory page, selecteaza Add to cart pentru produsul Sauce Labs Backpack
    //Step 4 - Verifica daca produsul a fost adaugat in cos si eticheta apare pe cosul de cumparaturi
    //Step 5 - Navigheaza la cosul de cumparaturi
    //Step 6 - Selecteaza butonul Remove
    //Step 7 - Verifica daca produsul a fost sters si eticheta nu mai este afisata
    @Test
    @Feature("Cart")
    @Severity(SeverityLevel.NORMAL)
    public void removeProductFromCartTest() {

        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);

        loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));

        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadgeText(), "1");

        inventoryPage.removeBackpackFromCart();
        Assert.assertFalse(inventoryPage.isCartBadgeDisplayed(), "Cosul nu este gol. Elementul nu a fost sters.");
    }

}