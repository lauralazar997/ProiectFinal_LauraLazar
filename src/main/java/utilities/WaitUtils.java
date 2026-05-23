package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    protected WebDriverWait wait;

    public WaitUtils(WebDriver driver) {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public void waitForVisibility(WebElement element) {

        wait.until(ExpectedConditions.visibilityOf(element));
    }


    public void waitForClickability(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }


    public static void waitForUrlContains(WebDriver driver, String text) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.urlContains(text));
    }
}