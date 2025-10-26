package org.example;

import org.example.utils.ExcelFileGenerator;

public class TestRunner {
    public static void main(String[] args) {
        // Generate Excel file for test data
        ExcelFileGenerator.createTestDataExcel();
        System.out.println("Excel file generated successfully!");
        System.out.println("You can now run the tests using: mvn test");
    }
}
