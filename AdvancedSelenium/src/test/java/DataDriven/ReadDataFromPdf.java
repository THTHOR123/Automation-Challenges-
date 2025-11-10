package DataDriven;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

public class ReadDataFromPdf {

    public static void main(String[] args) {
        String filePath = "C:\\Users\\User\\OneDrive\\Desktop\\Data\\Name.pdf";  // your PDF file
        Map<String, String> keyValuePairs = new HashMap<>();

        try (PDDocument document = Loader.loadPDF(new File(filePath))) {
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);

            // Split by line
            String[] lines = text.split("\\r?\\n");

            for (String line : lines) {
                // Example: "Name: John Doe" → Key=Name, Value=John Doe
                if (line.contains(":")) {
                    String[] parts = line.split(":", 2); // split only at first colon
                    String key = parts[0].trim();
                    String value = parts[1].trim();
                    keyValuePairs.put(key, value);
                }
            }

            // Print results
            keyValuePairs.forEach((k, v) -> 
                System.out.println("Key = " + k + " , Value = " + v));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
