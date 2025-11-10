package gsheet;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.model.ValueRange;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;

import java.io.FileInputStream;
import java.util.*;

public class PrivateGsheet {

    private static final String APPLICATION_NAME = "PrivateSheetReader";
    private static final String CREDENTIALS_PATH = "C:\\Users\\User\\Downloads\\gsheet-private-477306-1aae3ae4249a.json"; // 👈 Change this to your JSON key path

    /**
     * ✅ Extracts the spreadsheet ID from a Google Sheet URL.
     */
    private static String extractSheetId(String sheetUrl) {
        if (sheetUrl == null || sheetUrl.isEmpty()) {
            throw new IllegalArgumentException("Google Sheet URL cannot be null or empty");
        }

        // Example URL: https://docs.google.com/spreadsheets/d/<ID>/edit?usp=sharing
        String sheetId = null;
        if (sheetUrl.contains("/d/")) {
            int start = sheetUrl.indexOf("/d/") + 3;
            int end = sheetUrl.indexOf("/", start);
            if (end == -1) end = sheetUrl.length();
            sheetId = sheetUrl.substring(start, end);
        }

        if (sheetId == null || sheetId.isEmpty()) {
            throw new IllegalArgumentException("Invalid Google Sheet URL: unable to extract ID");
        }

        return sheetId;
    }

    /**
     * ✅ Reads private Google Sheet data and returns row data for a given TC_ID.
     *
     * @param sheetUrl    Full Google Sheet URL (edit/view/share)
     * @param sheetName   Sheet/tab name
     * @param targetTcId  TC_ID to search
     * @return Map<String, String> where keys = column headers and values = cell data
     */
    public static Map<String, String> getTestCaseData(String sheetUrl, String sheetName, String targetTcId) {
        Map<String, String> dataMap = new LinkedHashMap<>();

        try {
            // 🔹 Step 1: Extract Sheet ID from URL
            String spreadsheetId = extractSheetId(sheetUrl);
            System.out.println("📄 Extracted Sheet ID: " + spreadsheetId);

            // 🔹 Step 2: Authenticate with Service Account
            GoogleCredentials credentials = GoogleCredentials.fromStream(new FileInputStream(CREDENTIALS_PATH))
                    .createScoped(List.of("https://www.googleapis.com/auth/spreadsheets.readonly"));

            Sheets sheetsService = new Sheets.Builder(
                    GoogleNetHttpTransport.newTrustedTransport(),
                    JacksonFactory.getDefaultInstance(),
                    new HttpCredentialsAdapter(credentials)
            ).setApplicationName(APPLICATION_NAME).build();

            // 🔹 Step 3: Read all rows from the sheet
            String range = sheetName + "!A:Z";
            ValueRange response = sheetsService.spreadsheets().values()
                    .get(spreadsheetId, range)
                    .execute();

            List<List<Object>> values = response.getValues();
            if (values == null || values.isEmpty()) {
                System.out.println("⚠️ No data found in sheet: " + sheetName);
                return dataMap;
            }

            // 🔹 Step 4: Find header + matching row
            List<String> headers = null;
            for (List<Object> row : values) {
                if (row.isEmpty()) continue;

                String firstCell = row.get(0).toString().trim();

                // Detect header row
                if (firstCell.equalsIgnoreCase("TC_ID")) {
                    headers = new ArrayList<>();
                    for (Object cell : row) headers.add(cell.toString().trim());
                }
                // Match data row for given TC_ID
                else if (headers != null && firstCell.equalsIgnoreCase(targetTcId)) {
                    for (int i = 0; i < headers.size() && i < row.size(); i++) {
                        dataMap.put(headers.get(i), row.get(i).toString());
                    }
                    break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return dataMap;
    }

    // ✅ Example usage
    public static void main(String[] args) {
        String sheetUrl = "https://docs.google.com/spreadsheets/d/192GF3T1o0AE4HChrc3mz5emXOns_PtuzM8kY-v5dx34/edit?usp=sharing";
        String sheetName = "Beauty";
        String targetTcId = "BY001";

        Map<String, String> tcData = getTestCaseData(sheetUrl, sheetName, targetTcId);

        if (tcData.isEmpty()) {
            System.out.println("⚠️ No data found for TC_ID: " + targetTcId);
        } else {
            System.out.println("\n✅ Data found for TC_ID " + targetTcId + ":");
            tcData.forEach((k, v) -> System.out.println(k + " = " + v));
        }
    }
}
