package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


//Clasa in care se definesc elementele de tip WebElement necesare pentru pagina de Login
//si se creeaza metodele pentru adaugarea username-ului, parolei, clicklogin
//metoda de login cu introducerea datelor
//si metoda de getErrorMessage folosita pentru invalid login

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {

        super(driver);
    }

    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "h3[data-test='error']")
    private WebElement errorMessage;

    public void enterUsername(String username) {

        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {

        passwordField.sendKeys(password);
    }

    public void clickLogin() {

        loginButton.click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        waitUtils.waitForVisibility(errorMessage);
        return errorMessage.getText();
    }
}