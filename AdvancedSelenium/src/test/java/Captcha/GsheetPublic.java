package Captcha;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class GsheetPublic {

	public static void main(String[] args) {
		
		  String sheetUrl = "https://docs.google.com/spreadsheets/d/1zFh0XE4YiduL8cnGs2oH4gyDZNUcQlNAU9Cj3b2HAyI/export?format=csv&gid=0";

	        try {
	            URL url = new URL(sheetUrl);
	            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
	            conn.setRequestMethod("GET");

	            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
	            String line;

	            while ((line = reader.readLine()) != null) {
	                String[] values = line.split(","); // simple CSV parsing
	                for (String val : values) {
	                    System.out.print(val + " | ");
	                }
	                System.out.println();
	            }

	            reader.close();
	            conn.disconnect();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	}
}
