package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


import java.util.List;


//Clasa in care se initializeaza WebElements pentru elementele necesare din pagina de produs
//si in care se creeaza metodele pentru deschiderea meniului, adaugarea si stergerea produsului din cos
//deschiderea cosului, verifica daca sunt elemente in cos (badge displayed)
//metoda folosita in Navigation care da click pe About
//si metoda de logout
public class InventoryPage extends BasePage {

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    private WebElement addBackpackToCartButton;

    @FindBy(id = "remove-sauce-labs-backpack")
    private WebElement removeBackpackFromCartButton;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(className = "shopping_cart_badge")
    private List<WebElement> cartBadgeItem;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartButton;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutButton;

    @FindBy(id = "about_sidebar_link")
    private WebElement aboutLink;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;


    public void openMenu() {
        waitUtils.waitForClickability(menuButton);
        menuButton.click();
    }

    public void clickAbout() {
        waitUtils.waitForClickability(aboutLink);
        aboutLink.click();
    }


    public void addBackpackToCart() {
        addBackpackToCartButton.click();
    }

    public void removeBackpackFromCart() {
        removeBackpackFromCartButton.click();
    }

//metoda pentru a lua indexul de pe cos - atunci cand exista elemente in el
    public String getCartBadgeText() {
        waitUtils.waitForVisibility(cartBadge);
        return cartBadge.getText();
    }

//avem nevoie de CartBadge si ca lista - pentru assert-ul de la remove element from cart
//ca sa verificam daca este gol cosul
    public boolean isCartBadgeDisplayed() {
        return !cartBadgeItem.isEmpty();
    }

    public void openCart() {
        cartButton.click();
    }

    public void logout() {
        menuButton.click();
        waitUtils.waitForClickability(logoutButton);
        logoutButton.click();
    }
}