package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

//Clasa pentru pagina Cart cu constructor care mosteneste BasePage
// in care se creeaza metoda care da click pe butonul de Checkout
public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {

        super(driver);
    }

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    public void clickCheckout() {

        checkoutButton.click();
    }
}