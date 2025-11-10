package BrowserOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class DownloadInsecureFiles {

    public static void main(String[] args) {

        // ✅ Setup ChromeOptions
        ChromeOptions options = new ChromeOptions();

        // Disable Chrome’s download protection
        options.addArguments("--safebrowsing-disable-download-protection");
        options.addArguments("--allow-running-insecure-content");
        options.addArguments("--disable-features=InsecureDownloadWarnings");

        // Optional: treat insecure origin as secure
        options.addArguments("--unsafely-treat-insecure-origin-as-secure=https://www.crx4chrome.com");

        // ✅ Preferences for downloads
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("safebrowsing.enabled", "true"); // pretend Safe Browsing is enabled
        prefs.put("download.prompt_for_download", false); // no popup
        prefs.put("download.directory_upgrade", true);
        prefs.put("download.default_directory", "C:\\Downloads"); // change this path

        options.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        // ✅ Navigate to page
        driver.get("https://www.crx4chrome.com/crx/755/");

        // ✅ Find download link
        WebElement link = driver.findElement(By.xpath("//a[@title='Download Crx from Web Store']"));

        Actions act = new Actions(driver);
        act.scrollToElement(link).perform();

        link.click();

        // ✅ Done – file should auto-download into C:\Downloads
    }
}
