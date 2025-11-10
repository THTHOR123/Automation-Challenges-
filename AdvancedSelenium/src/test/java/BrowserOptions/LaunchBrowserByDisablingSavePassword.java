package BrowserOptions;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LaunchBrowserByDisablingSavePassword {

	public static void main(String[] args) {
		
		 ChromeOptions options = new ChromeOptions();

	        // Disable save password popup and leak detection
	        Map<String, Object> prefs = new HashMap<>();
	        prefs.put("credentials_enable_service", false);  // Disables Chrome credential service
	        prefs.put("profile.password_manager_enabled", false); // Disables password manager popup
	        prefs.put("profile.password_manager_leak_detection", false); // Disables leak detection

	        options.setExperimentalOption("prefs", prefs);

	        // Launch browser
	        WebDriver driver = new ChromeDriver(options);
	        driver.manage().window().maximize();
	        
	        driver.get("https://www.saucedemo.com/v1/");
	}
}
