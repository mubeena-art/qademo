package Test.pkg;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Basepkg.Baseclass;
import page.pkg.LoginPage;
import utilitiespkg.Excelutil;

public class LoginTest extends Baseclass {

    String excelPath =  "C:\\Users\\LENOVO\\Desktop\\login.xlsx";

    @Test(dataProvider = "loginDataProvider")
    public void testLogin(String usernameOrEmail, String password) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        if (!driver.getCurrentUrl().contains("login")) {
            driver.get("https://qademo.com/login");
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//input[@placeholder='Enter your username or email']")
        ));

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsernameOrEmail(usernameOrEmail);
        loginPage.enterPassword(password);
        Thread.sleep(500);
        loginPage.clickSignIn();

        System.out.println("Tested login for: " + usernameOrEmail);
        Thread.sleep(2500);

        if (!driver.getCurrentUrl().contains("login")) {
            System.out.println("Login Success for: " + usernameOrEmail);
        } else {
            System.out.println("Login Failed for: " + usernameOrEmail);
        }
    }

    @DataProvider(name = "loginDataProvider")
    public Object[][] getData() throws IOException {
        return Excelutil.getTestData(excelPath);
    }
}
















































