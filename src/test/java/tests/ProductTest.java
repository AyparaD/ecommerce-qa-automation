
package tests;

import org.testng.annotations.Listeners;
import utils.TestListener;
import base.BaseTest;
import pages.LoginPage;
import pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class ProductTest extends BaseTest {

    @Test
    public void verifyAddProductToCart() {

        // Login
        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.login("standard_user", "secret_sauce");

        // Add product
        InventoryPage inventoryPage =
                new InventoryPage(getDriver());

        inventoryPage.addBackpackToCart();

        // Verify cart badge
        String actualCount =
                inventoryPage.getCartBadgeCount();

        Assert.assertEquals(
                actualCount,
                "1",
                "Product was not added to cart!"
        );
    }

    @Test
    public void verifyRemoveProductFromCart() {

        // Login
        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.login("standard_user", "secret_sauce");

        // Add product first
        InventoryPage inventoryPage =
                new InventoryPage(getDriver());

        inventoryPage.addBackpackToCart();

        // Remove product
        inventoryPage.removeBackpackFromCart();

        // Verify cart badge disappears
        Assert.assertFalse(
                inventoryPage.isCartBadgeDisplayed(),
                "Cart badge should disappear after removing product!"
        );
    }
}
