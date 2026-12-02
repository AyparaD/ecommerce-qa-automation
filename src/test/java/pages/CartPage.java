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

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By cartIcon = By.className("shopping_cart_link");
    private By cartItem = By.className("cart_item");
    private By checkoutButton = By.id("checkout");

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Actions
    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
        wait.until(ExpectedConditions.urlContains("cart.html"));
        // Məhsulun həqiqətən səbətdə olduğunu yoxla
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartItem));
    }

    public void clickCheckout() {
        System.out.println("Before checkout click: " + driver.getCurrentUrl());

        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(checkoutButton));

        System.out.println("Checkout button displayed: " + button.isDisplayed());
        System.out.println("Checkout button enabled: " + button.isEnabled());

        button.click();

        try {
            wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));
        } catch (TimeoutException e) {
            System.out.println("Normal klik işləmədi, JS klik cəhd olunur. URL: "
                    + driver.getCurrentUrl());
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", driver.findElement(checkoutButton));
            wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));
        }

        System.out.println("After checkout click: " + driver.getCurrentUrl());
    }
}