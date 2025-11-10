package BrowserOptions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MockAudio {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();

        // Auto-allow microphone access
        options.addArguments("--use-fake-ui-for-media-stream");
        options.addArguments("--use-fake-device-for-media-stream");
        
        
        

        // Use a fake audio file (must be WAV)
        options.addArguments("--use-file-for-fake-audio-capture=C:\\Users\\User\\OneDrive\\Desktop\\Data\\sampleAudio.wav");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        // Open a site that uses microphone
        driver.get("");
	}
}
