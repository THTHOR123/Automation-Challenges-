package BrowserOptions;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DisableSaveAddressPopUp {

	public static void main(String[] args) {
		
		Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false); // disable save password
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("autofill.profile_enabled", false);   // disable save address popup

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://shoppersstack.com/");
	}
}
