package parsingFiles;

import org.apache.poi.ss.usermodel.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.*;
import java.util.*;

public class ExcelToJson {
    public static void main(String[] args) {
        String excelFilePath = "C:\\Users\\User\\OneDrive\\Desktop\\Data\\Address.xlsx"; // input file
        String jsonFilePath = "output.json";  // output file

        try (FileInputStream fis = new FileInputStream(excelFilePath);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheetAt(0); // first sheet
            Iterator<Row> rows = sheet.iterator();

            List<Map<String, Object>> dataList = new ArrayList<>();
            List<String> headers = new ArrayList<>();

            // 🔹 Read header row
            if (rows.hasNext()) {
                Row headerRow = rows.next();
                for (Cell cell : headerRow) {
                    headers.add(cell.getStringCellValue());
                }
            }

            // 🔹 Read data rows
            while (rows.hasNext()) {
                Row row = rows.next();
                Map<String, Object> rowData = new LinkedHashMap<>();

                for (int i = 0; i < headers.size(); i++) {
                    Cell cell = row.getCell(i);
                    Object value = null;

                    if (cell != null) {
                        switch (cell.getCellType()) {
                            case STRING:
                                value = cell.getStringCellValue();
                                break;
                            case NUMERIC:
                                // Detect date vs number
                                if (DateUtil.isCellDateFormatted(cell)) {
                                    value = cell.getDateCellValue().toString();
                                } else {
                                    value = cell.getNumericCellValue();
                                }
                                break;
                            case BOOLEAN:
                                value = cell.getBooleanCellValue();
                                break;
                            case FORMULA:
                                value = cell.getCellFormula();
                                break;
                            default:
                                value = "";
                        }
                    }
                    rowData.put(headers.get(i), value);
                }
                dataList.add(rowData);
            }

            // 🔹 Write JSON using Jackson
            ObjectMapper mapper = new ObjectMapper();
            mapper.enable(SerializationFeature.INDENT_OUTPUT); // pretty print
            mapper.writeValue(new File(jsonFilePath), dataList);

            System.out.println("✅ Excel successfully converted to JSON: " + jsonFilePath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
