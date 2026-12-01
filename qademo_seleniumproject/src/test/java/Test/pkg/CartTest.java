package Test.pkg;

import org.testng.annotations.Test;
import Basepkg.Baseclass;
import page.pkg.CartPage;

public class CartTest extends Baseclass {

    @Test
    public void testProceedToCheckout() throws InterruptedException {
        if (!driver.getCurrentUrl().contains("cart")) {
            driver.get("https://qademo.com/cart");
            Thread.sleep(2000);
        }

        CartPage cartPage = new CartPage(driver);
        cartPage.clickProceedToCheckout();
        
        Thread.sleep(3000);
    }
}