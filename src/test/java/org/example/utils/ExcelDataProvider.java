package org.example.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelDataProvider {

    @DataProvider(name = "bookingData")
    public static Iterator<Object[]> getBookingData() throws IOException {
        List<Object[]> data = new ArrayList<>();
        
        try (FileInputStream fis = new FileInputStream("src/test/resources/testdata/BookingTestData.xlsx");
             Workbook workbook = new XSSFWorkbook(fis)) {
            
            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rowIterator = sheet.iterator();
            
            // Skip header row
            if (rowIterator.hasNext()) {
                rowIterator.next();
            }
            
            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                Object[] rowData = new Object[5];
                
                rowData[0] = getCellValueAsString(row.getCell(0)); // Location
                rowData[1] = getCellValueAsString(row.getCell(1)); // Check-in date
                rowData[2] = getCellValueAsString(row.getCell(2)); // Check-out date
                rowData[3] = getCellValueAsString(row.getCell(3)); // Hotel name
                rowData[4] = getCellValueAsString(row.getCell(4)); // Expected hotel name for assertion
                
                data.add(rowData);
            }
        }
        
        return data.iterator();
    }
    
    private static String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return "";
        }
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf((int) cell.getNumericCellValue());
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
