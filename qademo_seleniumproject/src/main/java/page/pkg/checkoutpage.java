package page.pkg;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class checkoutpage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "(//input)[1]")
    WebElement firstNameField;

    @FindBy(xpath = "(//input)[2]")
    WebElement lastNameField;

    @FindBy(xpath = "//textarea | (//input)[3]")
    WebElement addressField;

    @FindBy(xpath = "//input[contains(@placeholder, '4242') or contains(@id, 'card')]")
    WebElement cardNumberField;

    @FindBy(xpath = "//input[contains(@placeholder, 'MM/YY')]")
    WebElement expiryDateField;

    @FindBy(xpath = "//input[contains(@placeholder, '123') or contains(@placeholder, 'CVV')]")
    WebElement cvvField;

    @FindBy(xpath = "(//input)[last()]")
    WebElement nameOnCardField;

    @FindBy(xpath = "//button[contains(text(), 'Place Order')]")
    WebElement placeOrderButton;

    // നിങ്ങൾ നൽകിയ കൃത്യമായ ലോഗ്ഔട്ട് XPath
    @FindBy(xpath = "//*[@id=\"root\"]/div/nav/div/div/div[2]/div/button")
    WebElement logoutButton;

    public checkoutpage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    public void fillCheckoutDetails(String fName, String lName, String address, 
                                    String cardNum, String expiry, String cvv, String cardName) throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        wait.until(ExpectedConditions.visibilityOf(firstNameField));
        Thread.sleep(1000);

        firstNameField.clear();
        firstNameField.sendKeys(fName);

        lastNameField.clear();
        lastNameField.sendKeys(lName);

        addressField.clear();
        addressField.sendKeys(address);

        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", cardNumberField);
        Thread.sleep(1000);

        cardNumberField.clear();
        cardNumberField.sendKeys(cardNum);

        expiryDateField.clear();
        expiryDateField.sendKeys(expiry);

        cvvField.clear();
        cvvField.sendKeys(cvv);

        nameOnCardField.clear();
        nameOnCardField.sendKeys(cardName);
        
        Thread.sleep(1000);
        System.out.println("Filled checkout form for: " + fName);
    }

    public void clickPlaceOrder() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", placeOrderButton);
        Thread.sleep(1000);
        
        try {
            wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton)).click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", placeOrderButton);
        }
        System.out.println("Clicked Place Order successfully.");
    }

    public void clickLogout() throws InterruptedException {
        Thread.sleep(2500);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        try {
            WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", logout);
            Thread.sleep(1000);
            logout.click();
            System.out.println("Clicked logout button successfully using XPath.");
        } catch (Exception e) {
            try {
                js.executeScript("arguments[0].click();", logoutButton);
                System.out.println("Clicked logout via JavaScript fallback.");
            } catch (Exception ex) {
                System.out.println("Failed to click logout button: " + ex.getMessage());
            }
        }
        Thread.sleep(2000);
    }
}