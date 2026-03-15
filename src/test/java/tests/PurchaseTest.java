
package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductPage;

public class PurchaseTest extends BaseClass {

    @BeforeTest
    public void start()
    {
        setup();
    }

    @Test
    public void purchaseProduct() throws Exception
    {
        LoginPage lp = new LoginPage(driver);
        lp.login("standard_user", "secret_sauce");

        ProductPage pp = new ProductPage(driver);
        pp.addProducts();
        pp.openCart();

        CartPage cp = new CartPage(driver);
        cp.clickCheckout();

        CheckoutPage co = new CheckoutPage(driver);
        co.enterDetails();
        co.finishOrder();

        String message = driver.findElement(
                org.openqa.selenium.By.className("complete-header"))
                .getText();

        Assert.assertEquals(message, "Thank you for your order!");
    }
}