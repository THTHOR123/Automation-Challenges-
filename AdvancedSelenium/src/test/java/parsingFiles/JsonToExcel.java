package parsingFiles;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.util.*;

public class JsonToExcel {
    public static void main(String[] args) {
        try {
            ObjectMapper mapper = new ObjectMapper();

            // 1️⃣ Read JSON file as List of Maps
            List<Map<String, Object>> jsonData = mapper.readValue(
                    new File("C:\\Users\\User\\OneDrive\\Desktop\\Data\\data.json"),
                    mapper.getTypeFactory().constructCollectionType(List.class, Map.class)
            );

            // 2️⃣ Flatten each JSON object
            List<Map<String, Object>> flattenedList = new ArrayList<>();
            for (Map<String, Object> obj : jsonData) {
                Map<String, Object> flatMap = new LinkedHashMap<>();
                flattenJson("", obj, flatMap);
                flattenedList.add(flatMap);
            }

            // 3️⃣ Create Excel workbook
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Data");

            // 4️⃣ Write header row
            if (!flattenedList.isEmpty()) {
                Row headerRow = sheet.createRow(0);
                Set<String> headers = flattenedList.get(0).keySet();
                int colIndex = 0;
                for (String key : headers) {
                    headerRow.createCell(colIndex++).setCellValue(key);
                }

                // 5️⃣ Write data rows
                int rowIndex = 1;
                for (Map<String, Object> data : flattenedList) {
                    Row row = sheet.createRow(rowIndex++);
                    int cellIndex = 0;
                    for (String key : headers) {
                        Object value = data.get(key);
                        row.createCell(cellIndex++).setCellValue(value != null ? value.toString() : "");
                    }
                }

                // 6️⃣ Auto-size columns
                for (int i = 0; i < headers.size(); i++) {
                    sheet.autoSizeColumn(i);
                }
            }

            // 7️⃣ Save Excel file
            FileOutputStream fos = new FileOutputStream("output_nested.xlsx");
            workbook.write(fos);
            fos.close();
            workbook.close();

            System.out.println("✅ Excel file created: output_nested.xlsx");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Recursive function to flatten nested JSON
     */
    private static void flattenJson(String parentKey, Map<String, Object> jsonObj, Map<String, Object> flatMap) {
        for (Map.Entry<String, Object> entry : jsonObj.entrySet()) {
            String key = parentKey.isEmpty() ? entry.getKey() : parentKey + "." + entry.getKey();
            Object value = entry.getValue();

            if (value instanceof Map) {
                flattenJson(key, (Map<String, Object>) value, flatMap);
            } else if (value instanceof List) {
                // Convert List to comma-separated string
                flatMap.put(key, String.join(", ", ((List<?>) value).stream().map(Object::toString).toList()));
            } else {
                flatMap.put(key, value);
            }
        }
    }
}
