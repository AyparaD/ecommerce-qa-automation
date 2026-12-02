
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By cartIcon = By.className("shopping_cart_link");
    private final By cartItem = By.className("cart_item");
    private final By checkoutButton = By.id("checkout");

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Actions
    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();

        wait.until(ExpectedConditions.urlContains("cart.html"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(cartItem));
    }

    public void clickCheckout() {

        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(checkoutButton)
        );

        try {
            button.click();

            wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));

        } catch (TimeoutException e) {

            System.out.println(
                    "Checkout navigation failed after normal click. Current URL: "
                            + driver.getCurrentUrl()
            );

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();",
                    driver.findElement(checkoutButton)
            );

            wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));
        }
    }
}