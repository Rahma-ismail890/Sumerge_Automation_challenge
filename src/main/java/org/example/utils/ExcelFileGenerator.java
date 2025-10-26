package org.example.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelFileGenerator {
    
    public static void createTestDataExcel() {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("BookingTestData");
            
            // Create header row
            Row headerRow = sheet.createRow(0);
            String[] headers = {"Location", "Check-in Date", "Check-out Date", "Hotel Name", "Expected Hotel Name"};
            
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }
            
            // Create data row
            Row dataRow = sheet.createRow(1);
            String[] data = {"Alexandria", "1 October 2024", "14 October 2024", "Tolip Hotel Alexandria", "Tolip Hotel Alexandria"};
            
            for (int i = 0; i < data.length; i++) {
                Cell cell = dataRow.createCell(i);
                cell.setCellValue(data[i]);
            }
            
            // Auto-size columns
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }
            
            // Write to file
            try (FileOutputStream fileOut = new FileOutputStream("src/test/resources/testdata/BookingTestData.xlsx")) {
                workbook.write(fileOut);
                System.out.println("Excel file created successfully!");
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        createTestDataExcel();
    }
}
