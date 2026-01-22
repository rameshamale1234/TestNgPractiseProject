package utils;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    private String filePath;
    private Workbook workbook;

    public ExcelUtils(String filePath) throws IOException {
        this.filePath = filePath;
        FileInputStream fis = new FileInputStream(filePath);
        workbook = new XSSFWorkbook(fis);
    }

    public String getCellData(String sheetName, int rowNum, int colNum) {
        Sheet sheet = workbook.getSheet(sheetName);
        Row row = sheet.getRow(rowNum);
        Cell cell = row.getCell(colNum);

        if (cell == null) return "";
        cell.setCellType(CellType.STRING);
        return cell.getStringCellValue();
    }

    public int getRowCount(String sheetName) {
        return workbook.getSheet(sheetName).getLastRowNum();
    }

    public int getColCount(String sheetName) {
        return workbook.getSheet(sheetName).getRow(0).getLastCellNum();
    }

    public Object[][] getSheetData(String sheetName) {
        Sheet sheet = workbook.getSheet(sheetName);
        int rows = getRowCount(sheetName);
        int cols = getColCount(sheetName);

        Object[][] data = new Object[rows][cols];

        for (int i = 1; i <= rows; i++) { // start from 1 to skip header
            for (int j = 0; j < cols; j++) {
                data[i - 1][j] = getCellData(sheetName, i, j);
            }
        }
        return data;
    }

    public void closeWorkbook() throws IOException {
        workbook.close();
    }
}
