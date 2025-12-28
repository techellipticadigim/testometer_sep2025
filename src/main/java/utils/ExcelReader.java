package utils;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;

public class ExcelReader {

    public static void main(String[] args) throws IOException {
        readExcel();
    }

    public static Object[][] readExcel() throws IOException {
        String path = "/Users/vaibhavsingh/Desktop/techelliptica-batches/testometer_sep2025/data/LoginData.xlsx";
        XSSFWorkbook wk = null;
        try {
            wk = new XSSFWorkbook(Files.newInputStream(new File(path).toPath()));
            XSSFSheet sheet = wk.getSheet("LoginTestData");
            int totalRows = sheet.getLastRowNum();
            int totalColumn = sheet.getRow(1).getLastCellNum();
            Object[][] data = new Object[totalRows][totalColumn];
            for (int i = 1; i <= totalRows; i++) {
                XSSFRow row = sheet.getRow(i);
                String firstName = row.getCell(0).getStringCellValue();
                String lastName = row.getCell(1).getStringCellValue();
                data[i - 1][0] = firstName;
                data[i - 1][1] = lastName;
            }
            return data;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (wk != null) {
                wk.close();
            }
        }


    }

}
