package datadriventesting.properties;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.bidi.BiDi;
import org.openqa.selenium.bidi.webextension.WebExtension;

import java.io.File;
import java.nio.file.Path;

public class OpenBrowserWithExtension {
    public static void main(String[] args) throws Exception {
        ChromeOptions options = new ChromeOptions();
        options.setBrowserVersion("120");
        WebDriver driver = new ChromeDriver(options);

       
    }
}
