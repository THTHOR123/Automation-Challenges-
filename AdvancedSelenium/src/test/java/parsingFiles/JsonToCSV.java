package parsingFiles;

import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.dataformat.csv.*;
import java.io.*;
import java.util.*;

public class JsonToCSV {

    public static void main(String[] args) {
        String jsonFilePath = "C:\\Users\\User\\OneDrive\\Desktop\\Data\\data.json";
        String csvFilePath = "output.csv";

        try {
            ObjectMapper mapper = new ObjectMapper();

            // Read JSON as a list of maps
            List<Map<String, Object>> jsonList = mapper.readValue(
                    new File(jsonFilePath),
                    List.class
            );

            // Flatten each record
            List<Map<String, Object>> flatList = new ArrayList<>();
            for (Map<String, Object> record : jsonList) {
                Map<String, Object> flatMap = new LinkedHashMap<>();
                flattenJson(record, flatMap, "");
                flatList.add(flatMap);
            }

            // Build CSV schema from keys
            CsvSchema.Builder schemaBuilder = CsvSchema.builder();
            for (String col : flatList.get(0).keySet()) {
                schemaBuilder.addColumn(col);
            }
            CsvSchema schema = schemaBuilder.build().withHeader();

            // Write to CSV
            CsvMapper csvMapper = new CsvMapper();
            csvMapper.writerFor(List.class)
                    .with(schema)
                    .writeValue(new File(csvFilePath), flatList);

            System.out.println("✅ Nested JSON successfully converted to CSV: " + csvFilePath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Recursive method to flatten JSON objects
    private static void flattenJson(Map<String, Object> src, Map<String, Object> target, String prefix) {
        for (Map.Entry<String, Object> entry : src.entrySet()) {
            String key = prefix.isEmpty() ? entry.getKey() : prefix + "." + entry.getKey();
            Object value = entry.getValue();

            if (value instanceof Map) {
                flattenJson((Map<String, Object>) value, target, key);
            } else if (value instanceof List) {
                target.put(key, value.toString()); // you can customize this part
            } else {
                target.put(key, value);
            }
        }
    }
}
