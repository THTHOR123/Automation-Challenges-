package gsheet;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;
import java.net.URL;
import java.util.*;

public class PublicGsheet {

    /**
     * ✅ Converts any Google Sheet link (edit/view/share) into an exportable XLSX link.
     */
    private static String convertToExportUrl(String sheetUrl) {
        if (sheetUrl == null || sheetUrl.isEmpty()) {
            throw new IllegalArgumentException("Sheet URL cannot be null or empty");
        }

        // Extract the Sheet ID between /d/ and /edit
        String sheetId = null;
        if (sheetUrl.contains("/d/")) {
            int start = sheetUrl.indexOf("/d/") + 3;
            int end = sheetUrl.indexOf("/", start);
            if (end == -1) end = sheetUrl.length();
            sheetId = sheetUrl.substring(start, end);
        }

        if (sheetId == null || sheetId.isEmpty()) {
            throw new IllegalArgumentException("Invalid Google Sheet URL: unable to find Sheet ID");
        }

        // ✅ Build export URL (for Excel)
        return "https://docs.google.com/spreadsheets/d/" + sheetId + "/export?format=xlsx";
    }

    /**
     * ✅ Reads data from a Google Sheet Excel export and returns row data for a given TC_ID.
     *
     * @param googleSheetUrl The original Google Sheet URL (any format)
     * @param sheetName      The name of the sheet to read
     * @param targetTcId     The TC_ID to match
     * @return               Map of column header → cell value
     */
    public static Map<String, String> getTestCaseData(String googleSheetUrl, String sheetName, String targetTcId) {
        Map<String, String> dataMap = new LinkedHashMap<>();

        try {
            // 🔹 Auto-convert URL to export format
            String excelUrl = convertToExportUrl(googleSheetUrl);
            System.out.println("🔗 Reading from export URL: " + excelUrl);

            try (InputStream inputStream = new URL(excelUrl).openStream();
                 Workbook workbook = new XSSFWorkbook(inputStream)) {

                Sheet sheet = workbook.getSheet(sheetName);
                if (sheet == null) {
                    System.out.println("❌ Sheet not found: " + sheetName);
                    return dataMap;
                }

                List<String> headers = new ArrayList<>();
                boolean headerFound = false;

                for (Row row : sheet) {
                    if (isRowEmpty(row)) continue;

                    String firstCellValue = getCellValue(row.getCell(0)).trim();

                    // 🔹 Detect header row
                    if (firstCellValue.equalsIgnoreCase("TC_ID")) {
                        headers.clear();
                        for (Cell cell : row) {
                            headers.add(getCellValue(cell).trim());
                        }
                        headerFound = true;
                    }
                    // 🔹 Detect matching data row
                    else if (headerFound && firstCellValue.equalsIgnoreCase(targetTcId)) {
                        for (int i = 0; i < headers.size(); i++) {
                            Cell cell = row.getCell(i);
                            dataMap.put(headers.get(i), getCellValue(cell));
                        }
                        break; // ✅ Stop after finding target TC_ID
                    }
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return dataMap;
    }

    /**
     * ✅ Helper: Converts any Excel cell value to a String
     */
    private static String getCellValue(Cell cell) {
        if (cell == null) return "";
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue();
            case NUMERIC -> {
                if (DateUtil.isCellDateFormatted(cell))
                    yield cell.getDateCellValue().toString();
                else
                    yield String.valueOf(cell.getNumericCellValue());
            }
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            case FORMULA -> cell.getCellFormula();
            default -> "";
        };
    }

    /**
     * ✅ Helper: Checks if an entire row is empty
     */
    private static boolean isRowEmpty(Row row) {
        if (row == null) return true;
        for (Cell cell : row) {
            if (cell != null && cell.getCellType() != CellType.BLANK && !getCellValue(cell).trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    // ✅ Example usage
    public static void main(String[] args) {
        String googleSheetUrl = "https://docs.google.com/spreadsheets/d/19lZiVhaC1Z_Un_lfMKGU3z9A0-kFGeWrURS2SbPFHlI/edit?usp=sharing";
        String sheetName = "Beauty";  // 👈 Sheet tab name
        String targetTcId = "BY002";  // 👈 Target test case ID

        Map<String, String> tcData = getTestCaseData(googleSheetUrl, sheetName, targetTcId);

        if (tcData.isEmpty()) {
            System.out.println("⚠️ No data found for TC_ID: " + targetTcId + " in sheet: " + sheetName);
        } else {
            System.out.println("\n✅ Data found in sheet '" + sheetName + "' for TC_ID " + targetTcId + ":");
            tcData.forEach((k, v) -> System.out.println(k + " = " + v));
        }
    }
}
