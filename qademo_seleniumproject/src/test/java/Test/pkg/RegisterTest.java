package Test.pkg;

import java.io.IOException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import Basepkg.Baseclass;
import page.pkg.RegisterPage;
import page.pkg.LoginPage; // ലോഗിൻ പേജ് ക്ലാസ് ഇമ്പോർട്ട് ചെയ്യുക
import utilitiespkg.Excelutil;

public class RegisterTest extends Baseclass {

    @BeforeClass
    public void resetToHome() {
        driver.manage().deleteAllCookies();
        driver.get(url);
    }

    @DataProvider(name = "registerExcelData")
    public Object[][] getExcelData() throws IOException {
        String excelPath = "C:\\Users\\LENOVO\\Desktop\\registers.xlsx";
        return Excelutil.getTestData(excelPath);
    }

    @Test(dataProvider = "registerExcelData")
    public void testUserRegistrationAndRedirect(String email, String phone, String username, String password, String confirmPassword) throws InterruptedException {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.ensureOnRegisterPage();
        
        registerPage.registerUser(email, phone, username, password, confirmPassword);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("login"));
        System.out.println("Successfully redirected to Sign In / Login page after registration!");

        
        driver.manage().deleteAllCookies();
        driver.get(url);
        Thread.sleep(2000);
    }
}