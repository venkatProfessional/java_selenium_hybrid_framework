package com.ecommerce.automation.utils;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtils {
    // Function 1: Read data from sheet
    public static Object[][] readExcelData(String filePath, String sheetName) {
        List<Object[]> data = new ArrayList<>();
        try (Workbook workbook = WorkbookFactory.create(new FileInputStream(filePath))) {
            Sheet sheet = workbook.getSheet(sheetName);
            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // Skip header
                Object[] rowData = new Object[row.getLastCellNum()];
                for (int i = 0; i < row.getLastCellNum(); i++) {
                    Cell cell = row.getCell(i);
                    if (cell != null) {
                        switch (cell.getCellType()) {
                            case STRING:
                                rowData[i] = cell.getStringCellValue();
                                break;
                            case NUMERIC:
                                rowData[i] = cell.getNumericCellValue();
                                break;
                            default:
                                rowData[i] = "";
                        }
                    } else {
                        rowData[i] = "";
                    }
                }
                data.add(rowData);
            }
        } catch (Exception e) {
            LogManager.error("Failed to read Excel", e);
        }
        return data.toArray(new Object[0][]);
    }

    // Function 2: Get row count
    public static int getRowCount(String filePath, String sheetName) {
        try (Workbook workbook = WorkbookFactory.create(new FileInputStream(filePath))) {
            return workbook.getSheet(sheetName).getLastRowNum();
        } catch (Exception e) {
            LogManager.error("Failed to get row count", e);
            return 0;
        }
    }

    // Function 3: Get cell value
    public static String getCellValue(String filePath, String sheetName, int row, int col) {
        try (Workbook workbook = WorkbookFactory.create(new FileInputStream(filePath))) {
            Cell cell = workbook.getSheet(sheetName).getRow(row).getCell(col);
            return cell != null ? cell.toString() : "";
        } catch (Exception e) {
            LogManager.error("Failed to get cell value", e);
            return "";
        }
    }
}