package page.pkg;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void clickProceedToCheckout() throws InterruptedException {
        By checkoutLocator = By.xpath("//*[@id=\"root\"]/div/main/div/div/div[2]/div[2]/div/div/div[2]/button");
        
        WebElement checkoutBtn = wait.until(ExpectedConditions.presenceOfElementLocated(checkoutLocator));
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", checkoutBtn);
        Thread.sleep(1000);

        try {
            wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn)).click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", checkoutBtn);
        }
        System.out.println("Clicked Proceed to Checkout button successfully!");
    }
}