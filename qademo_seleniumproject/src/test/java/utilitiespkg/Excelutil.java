package utilitiespkg;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelutil {

    public static Object[][] getTestData(String filepath) throws IOException {
        FileInputStream fis = new FileInputStream(filepath);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        // Reads the first sheet directly regardless of sheet name
        XSSFSheet sheet = workbook.getSheetAt(0);

        int rows = sheet.getLastRowNum();
        int colm = sheet.getRow(0).getLastCellNum();

        Object[][] data = new Object[rows][colm];
        DataFormatter formatter = new DataFormatter();

        for (int i = 1; i <= rows; i++) {
            for (int j = 0; j < colm; j++) {
                if (sheet.getRow(i) != null && sheet.getRow(i).getCell(j) != null) {
                    data[i - 1][j] = formatter.formatCellValue(sheet.getRow(i).getCell(j));
                } else {
                    data[i - 1][j] = "";
                }
            }
        }
        workbook.close();
        fis.close();

        return data;
    }
}