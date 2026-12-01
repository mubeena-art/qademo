package Test.pkg;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePageTest {
    WebDriver driver;
    WebDriverWait wait;

    public HomePageTest(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@type='email' or contains(@placeholder,'Email')]")
    WebElement emailField;

    @FindBy(xpath = "//input[@type='text' or contains(@placeholder,'Phone')]")
    WebElement phoneField;

    @FindBy(xpath = "//input[@name='username' or contains(@placeholder,'Username')]")
    WebElement usernameField;

    @FindBy(xpath = "(//input[@type='password'])[1]")
    WebElement passwordField;

    @FindBy(xpath = "(//input[@type='password'])[2]")
    WebElement confirmPasswordField;

    @FindBy(xpath = "//button[contains(.,'Create Account') or @type='submit']")
    WebElement createAccountButton;

    private void safeClick(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        } catch (Exception e) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
        }
    }

    public void enterEmail(String email) {
        WebElement emailBox = wait.until(ExpectedConditions.visibilityOf(emailField));
        emailBox.clear();
        emailBox.sendKeys(email);
    }

    public void enterPhone(String phone) {
        WebElement phoneBox = wait.until(ExpectedConditions.visibilityOf(phoneField));
        phoneBox.clear();
        phoneBox.sendKeys(phone);
    }

    public void enterUsername(String username) {
        WebElement userBox = wait.until(ExpectedConditions.visibilityOf(usernameField));
        userBox.clear();
        userBox.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement passBox = wait.until(ExpectedConditions.visibilityOf(passwordField));
        passBox.clear();
        passBox.sendKeys(password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        WebElement confirmPassBox = wait.until(ExpectedConditions.visibilityOf(confirmPasswordField));
        confirmPassBox.clear();
        confirmPassBox.sendKeys(confirmPassword);
    }

    public void clickCreateAccount() {
        safeClick(createAccountButton);
    }
}