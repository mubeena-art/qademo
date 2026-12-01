package Test.pkg;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.AfterClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import Basepkg.Baseclass;
import page.pkg.checkoutpage;

public class checkouttest extends Baseclass {
    checkoutpage checkoutPage;

    @DataProvider(name = "checkoutData")
    public Object[][] getCheckoutData() throws IOException {
    	String xlPath = "C:\\Users\\LENOVO\\Desktop\\payment.xlsx";
        FileInputStream fis = new FileInputStream(xlPath);
        XSSFWorkbook wb = new XSSFWorkbook(fis);
        XSSFSheet sheet = wb.getSheet("Sheet1");

        int rowCount = sheet.getLastRowNum();
        int colCount = 7;

        Object[][] data = new Object[rowCount][colCount];
        DataFormatter formatter = new DataFormatter();

        for (int i = 1; i <= rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                if (sheet.getRow(i) != null && sheet.getRow(i).getCell(j) != null) {
                    data[i - 1][j] = formatter.formatCellValue(sheet.getRow(i).getCell(j));
                } else {
                    data[i - 1][j] = "";
                }
            }
        }
        wb.close();
        fis.close();
        return data;
    }

    @Test(dataProvider = "checkoutData")
    public void testCheckoutDataDriven(String fName, String lName, String address, 
                                       String cardNum, String expiry, String cvv, String cardName) throws InterruptedException {
        
        System.out.println("Running Checkout Data -> Name: " + fName + " " + lName);

        checkoutPage = new checkoutpage(driver);
        checkoutPage.fillCheckoutDetails(fName, lName, address, cardNum, expiry, cvv, cardName);
        checkoutPage.clickPlaceOrder();

        Thread.sleep(3000);
    }

    @AfterClass
    public void logoutAfterAllCheckouts() throws InterruptedException {
        System.out.println("All data-driven checkout runs completed! Clicking logout...");
        if (checkoutPage == null) {
            checkoutPage = new checkoutpage(driver);
        }
        checkoutPage.clickLogout();
    }
}
