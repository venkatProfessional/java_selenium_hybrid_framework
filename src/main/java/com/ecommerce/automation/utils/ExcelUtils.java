package com.ecommerce.automation.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;

public class ExcelUtils {
    
    private static Workbook workbook;
    private static Sheet sheet;
    private static String filePath;
    
    public static void setExcelFile(String excelFilePath, String sheetName) {
        try {
            filePath = excelFilePath;
            FileInputStream file = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(file);
            sheet = workbook.getSheet(sheetName);
            LogManager.info("Excel file loaded: " + excelFilePath + " - Sheet: " + sheetName);
        } catch (Exception e) {
            LogManager.error("Failed to load Excel file: " + e.getMessage());
        }
    }
    
    public static String getCellData(int rowNumber, int columnNumber) {
        try {
            Cell cell = sheet.getRow(rowNumber).getCell(columnNumber);
            String cellValue = getCellValueAsString(cell);
            LogManager.info("Retrieved cell data: Row " + rowNumber + ", Column " + columnNumber + " = " + cellValue);
            return cellValue;
        } catch (Exception e) {
            LogManager.error("Failed to get cell data: " + e.getMessage());
            return "";
        }
    }
    
    public static void setCellData(String value, int rowNumber, int columnNumber) {
        try {
            Row row = sheet.getRow(rowNumber);
            if (row == null) {
                row = sheet.createRow(rowNumber);
            }
            Cell cell = row.getCell(columnNumber);
            if (cell == null) {
                cell = row.createCell(columnNumber);
            }
            cell.setCellValue(value);
            
            FileOutputStream fileOut = new FileOutputStream(filePath);
            workbook.write(fileOut);
            fileOut.close();
            LogManager.info("Set cell data: Row " + rowNumber + ", Column " + columnNumber + " = " + value);
        } catch (Exception e) {
            LogManager.error("Failed to set cell data: " + e.getMessage());
        }
    }
    
    public static int getRowCount() {
        try {
            int rowCount = sheet.getLastRowNum() + 1;
            LogManager.info("Row count: " + rowCount);
            return rowCount;
        } catch (Exception e) {
            LogManager.error("Failed to get row count: " + e.getMessage());
            return 0;
        }
    }
    
    public static int getColumnCount() {
        try {
            int columnCount = sheet.getRow(0).getLastCellNum();
            LogManager.info("Column count: " + columnCount);
            return columnCount;
        } catch (Exception e) {
            LogManager.error("Failed to get column count: " + e.getMessage());
            return 0;
        }
    }
    
    public static Object[][] getTestData(String sheetName) {
        try {
            sheet = workbook.getSheet(sheetName);
            int rowCount = getRowCount();
            int columnCount = getColumnCount();
            
            Object[][] data = new Object[rowCount - 1][columnCount];
            
            for (int i = 1; i < rowCount; i++) {
                for (int j = 0; j < columnCount; j++) {
                    data[i - 1][j] = getCellData(i, j);
                }
            }
            LogManager.info("Retrieved test data from sheet: " + sheetName);
            return data;
        } catch (Exception e) {
            LogManager.error("Failed to get test data: " + e.getMessage());
            return new Object[0][0];
        }
    }
    
    public static Map<String, String> getRowData(int rowNumber) {
        Map<String, String> rowData = new HashMap<>();
        try {
            Row headerRow = sheet.getRow(0);
            Row dataRow = sheet.getRow(rowNumber);
            
            for (int i = 0; i < headerRow.getLastCellNum(); i++) {
                String columnName = getCellValueAsString(headerRow.getCell(i));
                String cellValue = getCellValueAsString(dataRow.getCell(i));
                rowData.put(columnName, cellValue);
            }
            LogManager.info("Retrieved row data for row: " + rowNumber);
        } catch (Exception e) {
            LogManager.error("Failed to get row data: " + e.getMessage());
        }
        return rowData;
    }
    
    public static List<Map<String, String>> getAllSheetData(String sheetName) {
        List<Map<String, String>> allData = new ArrayList<>();
        try {
            setExcelFile(filePath, sheetName);
            int rowCount = getRowCount();
            
            for (int i = 1; i < rowCount; i++) {
                allData.add(getRowData(i));
            }
            LogManager.info("Retrieved all data from sheet: " + sheetName);
        } catch (Exception e) {
            LogManager.error("Failed to get all sheet data: " + e.getMessage());
        }
        return allData;
    }
    
    public static void closeWorkbook() {
        try {
            if (workbook != null) {
                workbook.close();
                LogManager.info("Excel workbook closed");
            }
        } catch (IOException e) {
            LogManager.error("Failed to close workbook: " + e.getMessage());
        }
    }
    
    private static String getCellValueAsString(Cell cell) {
        if (cell == null) return "";
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf((long) cell.getNumericCellValue());
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }
}
