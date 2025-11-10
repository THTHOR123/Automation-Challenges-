package BrowserOptions;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SpecifiedDownloadLocation {

	public static void main(String[] args) {
		
		 Map<String, Object> prefs = new HashMap<>();
	        prefs.put("download.default_directory", "C:\\Users\\User\\OneDrive\\Desktop\\Data"); // your path
	        prefs.put("download.prompt_for_download", false); // disable "Save As" dialog
	        prefs.put("safebrowsing.enabled", true); // bypass "This file may be dangerous" prompt

	        ChromeOptions options = new ChromeOptions();
	        options.setExperimentalOption("prefs", prefs);

	        // Launch Chrome
	        WebDriver driver = new ChromeDriver(options);
//	        driver.get("https://file-examples.com/index.php/sample-documents-download/sample-pdf-download/");
	        driver.get(
	                "https://dw.zobj.net/download/v1/bpPCrd05-VVOvpLFDo5CDSI1KO5touHfQwY3AJHj6Fbu6l2imnm4hj6gHWCjJcsblcXgaLZFCTV6G5fmScYTeUX_99eKA-udgHLkweDSMqT20eM7_NvwktOuNcm0/?a=&c=46&f=xxx.jpg&special=1759485819-MOq77YIj%2BLmT61F62LBFRpN1tvTzPYYVFZpW8G3k7p0%3D");
	}
}
