package Captcha;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import javax.imageio.ImageIO;

import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import net.sourceforge.tess4j.ITessAPI;
import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

public class ArithmeticCaptcha {

	public static void main(String[] args) throws Exception {
		
WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		
		driver.get("https://democaptcha.com/demo-form-eng/math-image.html?utm_source=chatgpt.com");
		
		
		WebElement img = driver.findElement(By.id("htest_image"));
		
		File aritImgfile = img.getScreenshotAs(OutputType.FILE);
		
		File dst = new File("arithmeticcaptcha.png");
		
		FileHandler.copy(aritImgfile, dst);
		
		
		 //processing image
		
		System.load("C:\\Users\\User\\Downloads\\opencv\\build\\java\\x64\\opencv_java4120.dll");

		
		String imagePath = "arithmeticcaptcha.png";
        Mat src = Imgcodecs.imread(imagePath);

        // Convert to grayscale
        Imgproc.cvtColor(src, src, Imgproc.COLOR_BGR2GRAY);

        // Apply binary threshold
        Imgproc.threshold(src, src, 150, 255, Imgproc.THRESH_BINARY);

        // Optionally: denoise small dots
        Imgproc.medianBlur(src, src, 3);

        // Save the processed image temporarily
        String processedPath = "processedImg.png";
        Imgcodecs.imwrite(processedPath, src);

        // Initialize Tesseract
        ITesseract tess = new Tesseract();
        tess.setDatapath("C:/Program Files/Tesseract-OCR/tessdata"); // path to tessdata folder
        tess.setLanguage("eng");
        tess.setVariable("tessedit_char_whitelist", "0123456789+-=*/?");
        tess.setVariable("user_defined_dpi", "70");
        tess.setPageSegMode(ITessAPI.TessPageSegMode.PSM_SINGLE_LINE);
        try {
            String text = tess.doOCR(new File(processedPath));
            System.out.println("Extracted text: " + text);
        } catch (TesseractException e) {
            e.printStackTrace();
        }
		
		 	

	        // ✅ 6. Close browser
	        driver.quit();
	}
}
