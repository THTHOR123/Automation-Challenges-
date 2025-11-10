package DataDriven;

import com.opencsv.CSVReaderHeaderAware;

import java.io.FileReader;
import java.util.*;

public class ReadDatafromCSV {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\User\\Downloads\\customers-100.csv";
        List<Map<String, String>> records = new ArrayList<>();

        try (CSVReaderHeaderAware reader = new CSVReaderHeaderAware(new FileReader(filePath))) {
            Map<String, String> row;
            while ((row = reader.readMap()) != null) {
                // Each row is a Map<header, value>
                records.add(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Generic search: fetch record based on any column
        String searchColumn = "Customer Id";   // Can be any column
        String searchValue = "DD37Cf93aecA6Dc";   // Value to search

        Map<String, String> foundRecord = null;
        for (Map<String, String> record : records) {
            if (record.get(searchColumn) != null && record.get(searchColumn).equalsIgnoreCase(searchValue)) {
                foundRecord = record;
                break;
            }
        }

        if (foundRecord != null) {
            System.out.println("Record as Map: " + foundRecord);

            // Access values directly without iteration
            for (String header : foundRecord.keySet()) {
                System.out.println(header + ": " + foundRecord.get(header));
            }
        } else {
            System.out.println("No record found for " + searchColumn + " = " + searchValue);
        }
    }
}
