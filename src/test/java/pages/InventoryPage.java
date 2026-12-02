
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class InventoryPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By addBackpackButton =
            By.id("add-to-cart-sauce-labs-backpack");

    private final By removeBackpackButton =
            By.id("remove-sauce-labs-backpack");

    private final By shoppingCartBadge =
            By.className("shopping_cart_badge");

    // Constructor
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Actions
    public void addBackpackToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addBackpackButton))
                .click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(shoppingCartBadge));
    }

    public void removeBackpackFromCart() {
        wait.until(ExpectedConditions.elementToBeClickable(removeBackpackButton))
                .click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(shoppingCartBadge));
    }

    // Validation methods
    public String getCartBadgeCount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(shoppingCartBadge))
                .getText();
    }

    public boolean isCartBadgeDisplayed() {
        return !driver.findElements(shoppingCartBadge).isEmpty();
    }
}
