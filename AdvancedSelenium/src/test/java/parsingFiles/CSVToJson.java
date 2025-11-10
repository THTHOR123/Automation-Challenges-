package parsingFiles;

import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;

import java.io.File;
import java.util.List;
import java.util.Map;

public class CSVToJson {
    public static void main(String[] args) {
        try {
            // Input CSV file
            File csvFile = new File("output.csv");
            // Output JSON file
            File jsonFile = new File("data.json");

            // Create CsvMapper for reading CSV
            CsvMapper csvMapper = new CsvMapper();
            CsvSchema csvSchema = CsvSchema.emptySchema().withHeader(); // First line as header

            // Read CSV as list of maps
            MappingIterator<Map<String, String>> iterator =
                    csvMapper.readerFor(Map.class).with(csvSchema).readValues(csvFile);

            List<Map<String, String>> csvData = iterator.readAll();

            // Convert to JSON using ObjectMapper
            ObjectMapper jsonMapper = new ObjectMapper();
            jsonMapper.enable(SerializationFeature.INDENT_OUTPUT);

            // Write JSON to file
            jsonMapper.writeValue(jsonFile, csvData);

            System.out.println("✅ Conversion completed successfully: " + jsonFile.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
