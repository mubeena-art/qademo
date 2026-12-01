package page.pkg;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage {
		    WebDriver driver;
		    WebDriverWait wait;

		    // Constructor
		    public Homepage(WebDriver driver) {
		        this.driver = driver;
		        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		        PageFactory.initElements(driver, this);
		    }

		    // Web Elements (Locators)
		    @FindBy(xpath = "//*[contains(normalize-space(),'QA Demo')]")
		    WebElement logo;

		    @FindBy(xpath = "//*[normalize-space()='Products']")
		    WebElement productsNavLink;

		    @FindBy(xpath = "//a[contains(@href,'cart')] | //button[contains(@aria-label,'cart')]") 
		    WebElement cartIcon;

		    @FindBy(xpath = "(//*[normalize-space()='Sign In'])[1]")
		    WebElement topSignInBtn;

		    @FindBy(xpath = "//*[normalize-space()='Sign Up']")
		    WebElement signUpBtn;

		    @FindBy(xpath = "//h1[contains(.,'Your Playground for')]")
		    WebElement mainHeading;

		    @FindBy(xpath = "//*[contains(normalize-space(),'Browse Products')]")
		    WebElement browseProductsBtn;

		    // Helper method for Safe Click (Waits for element and uses JS click as fallback)
		    private void safeClick(WebElement element) {
		        wait.until(ExpectedConditions.visibilityOf(element));
		        try {
		            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		        } catch (Exception e) {
		            JavascriptExecutor js = (JavascriptExecutor) driver;
		            js.executeScript("arguments[0].click();", element);
		        }
		    }

		    // Page Actions
		    public boolean isLogoDisplayed() {
		        return wait.until(ExpectedConditions.visibilityOf(logo)).isDisplayed();
		    }

		    public String getMainHeadingText() {
		        return wait.until(ExpectedConditions.visibilityOf(mainHeading)).getText();
		    }

		    public void clickBrowseProducts() {
		        safeClick(browseProductsBtn);
		    }

		    public void clickTopSignIn() {
		        safeClick(topSignInBtn);
		    }

		    public void clickSignUp() {
		        safeClick(signUpBtn);
		    }
		    public void clickCartIcon() {
		        safeClick(cartIcon);
		    }
		}