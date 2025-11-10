package BrowserOptions;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DebugBrowser {

	public static void main(String[] args) throws Exception {
		
			String debugProfilePath = "C:/ChromeDebugProfile";

	        // Launch Chrome manually in debug mode via Java
	        String chromePath = "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe";
	        String command = chromePath + " --remote-debugging-port=9222 --user-data-dir=" + debugProfilePath;

	        // Start Chrome process
	        Runtime.getRuntime().exec(command);

	        // Wait a few seconds for Chrome to start
	        Thread.sleep(5000);

	        // Connect Selenium to the running debug Chrome
	        ChromeOptions options = new ChromeOptions();
	        options.setExperimentalOption("debuggerAddress", "localhost:9222");

	        WebDriver driver = new ChromeDriver(options);
	        driver.manage().window().maximize();

	        // Test site
	        driver.get("https://webrtc.github.io/samples/src/content/getusermedia/gum/");
	}
}
