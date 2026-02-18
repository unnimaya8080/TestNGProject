package utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;



import java.io.FileInputStream;
import java.io.IOException;
import java.util.Hashtable;

public class ExcelUtilsHashtable {


    public static Object[][] readExcelAsHashTable(String filePath, String sheetName) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet =  workbook.getSheet(sheetName);

        int rowCount = sheet.getPhysicalNumberOfRows();
        int colCount = sheet.getRow(0).getLastCellNum(); // first row = header

        Object[][] data = new Object[rowCount - 1][1]; // each row gives one Hashtable

        for (int i = 1; i < rowCount; i++) { // start from 1 to skip header
            Row row = sheet.getRow(i);
            Hashtable<String, String> table = new Hashtable<String, String>();

            for (int j = 0; j < colCount; j++) {
                String key = sheet.getRow(0).getCell(j).toString(); // header
                String value = row.getCell(j) != null ? row.getCell(j).toString() : "";
                table.put(key, value);
            }

            data[i - 1][0] = table;
        }

        workbook.close();
        fis.close();
        return data;
    }
	
	
	
}
