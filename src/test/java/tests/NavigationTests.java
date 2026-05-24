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
import utilities.WaitUtils;


public class NavigationTests extends BaseTest {

    LoginPage loginPage;
    InventoryPage inventoryPage;


    //Step 1 - Navigheaza la pagina de login
    //Step 2 - Introdu un username si o parola valida
    //Step 3 - Apasa butonul Login
    //Step 4 - Verifica daca login s-a realizat cu succes si URL-ul s-a modificat si contine "inventory
    //Step 5 - Selecteaza butonul de meniu
    //Step 6 - Selecteaza butonul About
    //Step 7 - Verifica daca navigarea s-a realizat cu succes si URL-ul contine "saucelabs"
    //Step 8 - Navigheaza inapoi, selectand butonul Back
    //Step 9 - Verifica daca URL-ul contine din nou "inventory" si s-a revenit pe pagina de produse
    @Test
    @Feature("Navigation")
    @Severity(SeverityLevel.MINOR)
    public void navigationTests() {

        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);

        loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));

        inventoryPage.openMenu();

        inventoryPage.clickAbout();

        WaitUtils.waitForUrlContains(driver, "saucelabs");
        Assert.assertTrue(driver.getCurrentUrl().contains("saucelabs"));

        driver.navigate().back();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }
}
