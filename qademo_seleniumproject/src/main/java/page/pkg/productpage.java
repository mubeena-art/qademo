package page.pkg;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class productpage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//a[contains(@href, '/cart')]")
    WebElement cartIcon;

    public productpage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    // 14 പ്രൊഡക്റ്റുകളും പൂർണ്ണമായി എടുത്ത് ഓഡിറ്റ് ചെയ്യുകയും, 5 എണ്ണം കാർട്ടിലേക്ക് ആഡ് ചെയ്യുകയും ചെയ്യുന്നു
    public void auditAllProductsAndAddAvailableToCart() throws InterruptedException, IOException {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        if (!driver.getCurrentUrl().contains("catalog")) {
            driver.get("https://qademo.com/catalog");
        }
        Thread.sleep(3000);

        // പേജ് താഴേക്ക് സ്ക്രോൾ ചെയ്ത് എല്ലാ പ്രൊഡക്റ്റുകളും ലോഡ് ചെയ്യുന്നു
        for (int s = 0; s < 3; s++) {
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(1500);
        }
        // തിരികെ മുകളിലേക്ക് വരുന്നു
        js.executeScript("window.scrollTo(0, 0);");
        Thread.sleep(1000);

        // കാറ്റലോഗ് പേജിലെ എല്ലാ പ്രൊഡക്റ്റ് ലിങ്കുകളും കൃത്യമായി കളക്ട് ചെയ്യുന്നു
        List<WebElement> productElements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
            By.xpath("//a[contains(@href, '/product/') or contains(@href, 'product')] | //div[contains(@class, 'product') or contains(@class, 'card')]//a")
        ));
        
        List<String> productUrls = new ArrayList<>();
        for (WebElement el : productElements) {
            String href = el.getAttribute("href");
            if (href != null && !productUrls.contains(href)) {
                productUrls.add(href);
            }
        }

        System.out.println("Total unique products found for audit & cart: " + productUrls.size());

        int addedToCartCount = 0;

        // ഓരോ പ്രൊഡക്റ്റ് URL-ഉം ലൂപ്പ് ചെയ്ത് ഓപ്പൺ ചെയ്യുന്നു
        for (int i = 0; i < productUrls.size(); i++) {
            String url = productUrls.get(i);
            driver.get(url);
            Thread.sleep(3500); // പേജ് ലോഡ് ആകാൻ കൃത്യമായ വെയിറ്റ്

            System.out.println("--------------------------------------------------");
            System.out.println("Auditing Product #" + (i + 1) + " | URL: " + url);

            // 7 കാര്യങ്ങൾ പരിശോധിക്കുന്നു
            validateProductDetails(i + 1);

            // സ്റ്റോക്കുള്ളവ മാത്രം 5 എണ്ണം വരെ കാർട്ടിലേക്ക് ആഡ് ചെയ്യുന്നു
            if (addedToCartCount < 5) {
                try {
                    List<WebElement> addToCartButtons = driver.findElements(By.xpath("//button[contains(., 'Add to Cart')]"));
                    if (!addToCartButtons.isEmpty() && addToCartButtons.get(0).isEnabled()) {
                        WebElement addBtn = addToCartButtons.get(0);
                        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", addBtn);
                        Thread.sleep(1000);
                        
                        try {
                            addBtn.click();
                        } catch (Exception e) {
                            js.executeScript("arguments[0].click();", addBtn);
                        }
                        
                        addedToCartCount++;
                        System.out.println("SUCCESS: Clicked 'Add to Cart' for Product #" + (i + 1) + " (Total added: " + addedToCartCount + ")");
                        Thread.sleep(2000);
                    } else {
                        System.out.println("Skipped: Product #" + (i + 1) + " is Out of Stock (Button disabled or missing).");
                    }
                } catch (Exception e) {
                    System.out.println("Failed to click Add to Cart: " + e.getMessage());
                }
            }
        }

        // ആവശ്യത്തിന് പ്രൊഡക്റ്റുകൾ ആഡ് ചെയ്ത ശേഷം കാർട്ട് പേജിലേക്ക് പോകുന്നു
        System.out.println("--------------------------------------------------");
        System.out.println("Navigating to Cart page now...");
        try {
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", cartIcon);
            Thread.sleep(1000);
            cartIcon.click();
            System.out.println("Navigated to Cart page successfully via icon click.");
        } catch (Exception e) {
            driver.get("https://qademo.com/cart");
            System.out.println("Navigated to Cart page via URL fallback.");
        }

        Thread.sleep(3000);
    }

    private void validateProductDetails(int productIndex) throws IOException {
        List<String> missingItems = new ArrayList<>();
        String productName = "Product_" + productIndex;

        // 1. Product Name
        try {
            WebElement nameEl = driver.findElement(By.xpath("//h1 | //h2[1]"));
            String nameText = nameEl.getText().trim();
            if (nameText.isEmpty()) {
                missingItems.add("Name");
            } else {
                productName = nameText.replaceAll("[^a-zA-Z0-9]", "_");
            }
        } catch (Exception e) {
            missingItems.add("Name");
        }

        // 2. Product Image
        try {
            WebElement imgEl = driver.findElement(By.xpath("//main//img | //div[contains(@class,'grid')]//img"));
            Boolean isImageLoaded = (Boolean) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].complete && typeof arguments[0].naturalWidth != 'undefined' && arguments[0].naturalWidth > 0", imgEl);
            if (isImageLoaded == null || !isImageLoaded) {
                missingItems.add("Image");
            }
        } catch (Exception e) {
            missingItems.add("Image");
        }

        // 3. Price
        try {
            WebElement priceEl = driver.findElement(By.xpath("//*[contains(text(), '$')]"));
            if (priceEl.getText().trim().isEmpty()) {
                missingItems.add("Price");
            }
        } catch (Exception e) {
            missingItems.add("Price");
        }

        // 4. Description
        try {
            WebElement descEl = driver.findElement(By.xpath("//p[string-length(normalize-space(text())) > 5]"));
            if (descEl.getText().trim().isEmpty()) {
                missingItems.add("Description");
            }
        } catch (Exception e) {
            missingItems.add("Description");
        }

        // 5. Free packaging and handling
        if (driver.findElements(By.xpath("//*[contains(text(), 'Free packaging and handling')]")).isEmpty()) {
            missingItems.add("Free packaging and handling");
        }

        // 6. Fast shipping available
        if (driver.findElements(By.xpath("//*[contains(text(), 'Fast shipping available')]")).isEmpty()) {
            missingItems.add("Fast shipping available");
        }

        // 7. Add to Cart Button presence
        if (driver.findElements(By.xpath("//button[contains(., 'Add to Cart')]")).isEmpty()) {
            missingItems.add("Add to Cart Button");
        }

        // എന്തെങ്കിലും മിസ്സ് ആയിട്ടുണ്ടെങ്കിൽ സ്ക്രീൻഷോട്ട് എടുക്കുന്നു
        if (!missingItems.isEmpty()) {
            System.out.println("FAIL -> " + productName + " is missing: " + missingItems);
            takeScreenshot(productName);
        } else {
            System.out.println("PASS -> All 7 details are present for: " + productName);
        }
    }

    public void takeScreenshot(String fileName) throws IOException {
        File dir = new File("./Screenshots");
        if (!dir.exists()) {
            dir.mkdirs();
        }

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File("./Screenshots/" + fileName + "_MissingDetails.png");
        Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Screenshot saved to: " + dest.getAbsolutePath());
    }
}




















//import java.time.Duration;
//import java.util.List;
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class productpage {
//    WebDriver driver;
//    WebDriverWait wait;
//
//    @FindBy(xpath = "//a[contains(@href, '/cart')]")
//    WebElement cartIcon;
//
//    public productpage(WebDriver driver) {
//        this.driver = driver;
//        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//        PageFactory.initElements(driver, this);
//    }
//
//    public void addFourProductsAndGoToCart() throws InterruptedException {
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//
//        // 1. പേജ് പൂർണ്ണമായി ലോഡ് ആകാൻ വെയിറ്റ് ചെയ്യുന്നു
//        System.out.println("Waiting for product catalog to load completely...");
//        Thread.sleep(5000);
//
//        // 2. പേജിലുള്ള എല്ലാ ബട്ടണുകളും കണ്ടെടുന്നു
//        List<WebElement> allButtons = driver.findElements(By.xpath("//main//button"));
//        System.out.println("Total buttons found on catalog page: " + allButtons.size());
//
//        // നിങ്ങൾ ആവശ്യപ്പെട്ട 6, 10, 11, 14 എന്നീ പൊസിഷനുകൾ (Index: 5, 9, 10, 13)
//        int[] targetIndexes = {5, 9, 10, 13};
//
//        for (int idx : targetIndexes) {
//            try {
//                if (idx < allButtons.size()) {
//                    WebElement btn = allButtons.get(idx);
//                    
//                    // സ്ക്രീനിന്റെ നടുവിലേക്ക് സ്ക്രോൾ ചെയ്യുന്നു
//                    js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", btn);
//                    Thread.sleep(1500);
//
//                    // ജാവാസ്ക്രിപ്റ്റ് വഴി ഫോഴ്സ് ക്ലിക്ക് ചെയ്യുന്നു
//                    js.executeScript("arguments[0].click();", btn);
//                    System.out.println("SUCCESS: Clicked product at index number " + (idx + 1));
//                    Thread.sleep(2000);
//                } else {
//                    System.out.println("Index " + (idx + 1) + " is out of range. Total available: " + allButtons.size());
//                }
//            } catch (Exception e) {
//                System.out.println("FAILED to click product index " + (idx + 1) + " -> Error: " + e.getMessage());
//            }
//        }
//
//        // 3. കാർട്ട് പേജിലേക്ക് പോകുന്നു
//        Thread.sleep(2000);
//        try {
//            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", cartIcon);
//            Thread.sleep(1000);
//            cartIcon.click();
//            System.out.println("Navigated to Cart page successfully.");
//        } catch (Exception e) {
//            driver.get("https://qademo.com/cart");
//            System.out.println("Navigated to Cart page via URL fallback.");
//        }
//
//        Thread.sleep(3000);
//    }
//}