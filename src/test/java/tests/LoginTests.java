package tests;

import base.BaseTest;
import groovy.util.logging.Log;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utilities.ConfigReader;

public class LoginTests extends BaseTest {

    LoginPage loginPage;

    //Step 1 - Navigheaza la pagina de login
    //Step 2 - Introdu un username si o parola valida
    //Step 3 - Apasa butonul Login
    //Step 4 - Verifica daca login s-a realizat cu succes si URL-ul s-a modificat si contine "inventory"

    @Test
    public void validLoginTest() {
        loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.USERNAME, ConfigReader.PASSWORD);
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }


    //Step 1 - Navigheaza la pagina de login
    //Step 2 - Introdu valori invalide pentru username si password
    //Step 3 - Apasa butonul Login
    //Step 4 - Verifica daca login a esuat si banner-ul este afisat
    @Test
    public void invalidLoginTest() {
        loginPage = new LoginPage(driver);
        loginPage.login("invalid_user", "invalid_password");
        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username and password do not match any user in this service");
    }
}