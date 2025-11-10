package BrowserOptions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MockCamera {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		
		options.addArguments("--use-fake-device-for-media-stream");
	    options.addArguments("--use-fake-ui-for-media-stream");
	    
	    options.addArguments("--use-file-for-fake-video-capture=C:\\Users\\User\\OneDrive\\Pictures\\Camera Roll\\output.y4m");
	    
	    WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        // Open a site that uses camera (WebRTC test page)
        driver.get("https://webrtc.github.io/samples/src/content/devices/input-output/");
	    
	    
	}
}
