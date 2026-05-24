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

public class LogoutTests extends BaseTest {

    LoginPage loginPage;
    InventoryPage inventoryPage;



    //Step 1 - Navigheaza la pagina de login
    //Step 2 - Introdu un username si o parola valida
    //Step 3 - Apasa butonul Login
    //Step 4 - Verifica daca login s-a efectuat cu succes si URL-ul contine "inventory"
    //Step 5 - Apasa pe butonul de meniu
    //Step 6 - Apasa pe butonul de Logout
    //Step 7 - Verifica daca logout s-a efectuat cu succes si URL-ul NU mai contine "inventory"
    @Test
    @Feature("Logout")
    @Severity(SeverityLevel.NORMAL)
    public void logoutTest() {

        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);

        loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));

        inventoryPage.logout();

        Assert.assertFalse(driver.getCurrentUrl().contains("inventory"));

    }
}