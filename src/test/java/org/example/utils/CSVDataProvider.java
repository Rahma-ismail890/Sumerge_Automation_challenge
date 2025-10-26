package org.example.utils;

import org.testng.annotations.DataProvider;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CSVDataProvider {

    @DataProvider(name = "bookingData")
    public static Iterator<Object[]> getBookingData() throws IOException {
        List<Object[]> data = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader("src/test/resources/testdata/BookingTestData.csv"))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue; // Skip header row
                }
                
                String[] values = line.split(",");
                Object[] rowData = new Object[values.length];
                
                for (int i = 0; i < values.length; i++) {
                    rowData[i] = values[i].trim();
                }
                
                data.add(rowData);
            }
        }
        
        return data.iterator();
    }
}
