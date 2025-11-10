package BrowserOptions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DisableSSLError {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		
		options.setAcceptInsecureCerts(true);
		options.addArguments("--ignore-certificate-errors");
		
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://self-signed.badssl.com/");
	}
}
