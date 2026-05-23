package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

//clasa care initializeaza WebElements pentru Checkout - firstNameField, lastNameField, postalCodeField
//continueButton, finishButton, confirmationMessage
//si creeaza metodele de checkout si getConfirmationMessage
public class CheckoutPage extends BasePage {

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "finish")
    private WebElement finishButton;

    @FindBy(className = "complete-header")
    private WebElement confirmationMessage;

    public void completeCheckout(String firstName, String lastName, String postalCode) {

        firstNameField.sendKeys(firstName);
        lastNameField.sendKeys(lastName);
        postalCodeField.sendKeys(postalCode);

        continueButton.click();
        finishButton.click();
    }

    public String getConfirmationMessage() {
        waitUtils.waitForVisibility(confirmationMessage);
        return confirmationMessage.getText();
    }
}