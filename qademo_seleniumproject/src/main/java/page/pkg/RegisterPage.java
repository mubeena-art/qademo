package page.pkg;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage {
    WebDriver driver;
    WebDriverWait wait;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[contains(text(),'Sign Up')] | //button[contains(text(),'Sign Up')]")
    private WebElement signUpNavButton;

    @FindBy(xpath = "//input[@placeholder='john@example.com']") 
    private WebElement emailField;

    @FindBy(xpath = "//input[@placeholder='+1 (555) 123-4567']") 
    private WebElement phoneField;

    @FindBy(xpath = "//input[contains(@placeholder, 'johndoe')]") 
    private WebElement usernameField;

    @FindBy(xpath = "//input[@placeholder='Create a strong password']") 
    private WebElement passwordField;

    @FindBy(xpath = "//input[@placeholder='Re-enter your password']") 
    private WebElement confirmPasswordField;

    @FindBy(xpath = "//button[contains(., 'Create Account')]") 
    private WebElement createAccountButton;

    public void ensureOnRegisterPage() {
        try {
            if (!emailField.isDisplayed()) {
                wait.until(ExpectedConditions.elementToBeClickable(signUpNavButton)).click();
            }
        } catch (Exception e) {
            wait.until(ExpectedConditions.elementToBeClickable(signUpNavButton)).click();
        }
        wait.until(ExpectedConditions.visibilityOf(emailField));
    }

    private void clearAndType(WebElement element, String text) {
        element.click();
        element.sendKeys(Keys.CONTROL + "a");
        element.sendKeys(Keys.BACK_SPACE);
        if (text != null && !text.isEmpty()) {
            element.sendKeys(text);
        }
    }

    public void clickCreateAccount() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", createAccountButton);
        
        try {
            wait.until(ExpectedConditions.elementToBeClickable(createAccountButton)).click();
        } catch (Exception e1) {
            try {
                js.executeScript("arguments[0].click();", createAccountButton);
            } catch (Exception e2) {
                confirmPasswordField.sendKeys(Keys.ENTER);
            }
        }
    }

    public void registerUser(String email, String phone, String username, String password, String confirmPassword) {
        clearAndType(emailField, email);
        clearAndType(phoneField, phone);
        clearAndType(usernameField, username);
        clearAndType(passwordField, password);
        clearAndType(confirmPasswordField, confirmPassword);

        clickCreateAccount();
    }
}