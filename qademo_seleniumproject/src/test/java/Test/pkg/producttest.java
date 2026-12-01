package Test.pkg;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import Basepkg.Baseclass;
import page.pkg.productpage;

public class producttest extends Baseclass {
    productpage pdtPage;

    @Test
    public void testAllProductsAuditAndCartFlow() throws InterruptedException, IOException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        System.out.println("Starting Full Product Audit and Cart Test Execution...");

        // കാറ്റലോഗ് പേജിലേക്ക് പോകുന്നു
        driver.get("https://qademo.com/catalog");
        wait.until(ExpectedConditions.urlContains("catalog"));
        Thread.sleep(3000);

        // productpage ഒബ്ജക്റ്റ് ഉണ്ടാക്കി ഓഡിറ്റിംഗും കാർട്ട് ഫ്ലോയും റൺ ചെയ്യുന്നു
        pdtPage = new productpage(driver);
        pdtPage.auditAllProductsAndAddAvailableToCart();

        System.out.println("Product audit and cart flow test execution completed successfully!");
    }
}
































//import java.io.IOException;
//import java.time.Duration;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.annotations.Test;
//import Basepkg.Baseclass;
//import page.pkg.productpage;
//
//public class producttest extends Baseclass {
//    productpage pdtPage;
//
//    @Test
//    public void testAddSpecificProductsAndCart() throws InterruptedException, IOException {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//
//        System.out.println("Starting Product Test Execution via XML Suite...");
//
//        // ഡ്രൈവർ കറക്റ്റ് ആണെന്ന് ഉറപ്പാക്കാൻ നേരിട്ട് കാറ്റലോഗ് പേജിലേക്ക് പോകുന്നു
//        driver.get("https://qademo.com/catalog");
//        
//        // പേജ് ലോഡ് ആയെന്ന് ഉറപ്പുവരുത്തുന്നു
//        wait.until(ExpectedConditions.urlContains("catalog"));
//        Thread.sleep(3000);
//
//        // പ്രൊഡക്റ്റ് പേജ് ഒബ്ജക്റ്റ് ഉണ്ടാക്കി ആ 4 പ്രൊഡക്റ്റുകൾ മാത്രം ആഡ് ചെയ്ത് കാർട്ടിലേക്ക് പോകുന്നു
//        pdtPage = new productpage(driver);
//        pdtPage.addFourProductsAndGoToCart();
//
//        System.out.println("Product test execution completed successfully in Suite!");
//    }
//}