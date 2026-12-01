package page.pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterUsernameOrEmail(String user) {
        WebElement username = driver.findElement(By.xpath("//input[@placeholder='Enter your username or email']"));
        username.click();
        username.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        username.sendKeys(user);
    }

    public void enterPassword(String pass) {
        WebElement password = driver.findElement(By.xpath("//input[@placeholder='Enter your password']"));
        password.click();
        password.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        password.sendKeys(pass);
    }

    public void clickSignIn() {
        WebElement btn;
        try {            btn = driver.findElement(By.xpath("//*[@id=\"root\"]/div/main/div/div/div[3]/div/form/button"));
        } catch (Exception e) {
            btn = driver.findElement(By.xpath("//*[@id=\"root\"]/div/main/div/div/div[2]/div/form/button"));
        }

        try {
            btn.click();
        } catch (Exception e) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", btn);
        }
    }
}