package Captcha;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

public class ImageCaptcha {

	public static void main(String[] args) throws IOException, TesseractException {
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		
		driver.get("https://captcha.com/demos/features/captcha-demo.aspx");
		
		
		WebElement img = driver.findElement(By.id("demoCaptcha_CaptchaImage"));
		
		File imgfile = img.getScreenshotAs(OutputType.FILE);
		
		File dst = new File("captcha.png");
		
		FileHandler.copy(imgfile, dst);
		
		
		 	ITesseract tesseract = new Tesseract();
	        tesseract.setDatapath("C:\\Program Files\\Tesseract-OCR\\tessdata"); // Path to tessdata
	        tesseract.setLanguage("eng"); // Language: English

	        // ✅ 5. Perform OCR on the captured image
	        String extractedText = tesseract.doOCR(dst);

	        System.out.println("\n🧠 Extracted Text:");
	        System.out.println(extractedText);

	        // ✅ 6. Close browser
	        driver.quit();
		
	}
}
