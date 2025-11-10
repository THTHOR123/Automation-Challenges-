package practice;

import java.io.File;
import java.time.Duration;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.Size;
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

public class Demo {
    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.get("https://democaptcha.com/demo-form-eng/math-image.html");

        WebElement img = driver.findElement(By.id("htest_image"));
        File captchaFile = img.getScreenshotAs(OutputType.FILE);
        FileHandler.copy(captchaFile, new File("arithmeticcaptcha.png"));

        System.load("C:\\Users\\User\\Downloads\\opencv\\build\\java\\x64\\opencv_java4120.dll");

        String imagePath = "arithmeticcaptcha.png";
        Mat src = Imgcodecs.imread(imagePath, Imgcodecs.IMREAD_GRAYSCALE);

        // ✅ Step 1: Light blur (reduces noise but keeps symbols visible)
        Imgproc.GaussianBlur(src, src, new Size(3, 3), 0);

        // ✅ Step 2: Adaptive thresholding (better for mixed contrast)
        Imgproc.adaptiveThreshold(src, src, 255, Imgproc.ADAPTIVE_THRESH_MEAN_C,
                Imgproc.THRESH_BINARY_INV, 15, 8);

        // ✅ Step 3: Invert to black text on white background
        Core.bitwise_not(src, src);

        // ✅ Step 4: Save processed image
        String processedPath = "processedImg.png";
        Imgcodecs.imwrite(processedPath, src);

        // ✅ Step 5: Tesseract setup
        ITesseract tess = new Tesseract();
        tess.setDatapath("C:/Program Files/Tesseract-OCR/tessdata");
        tess.setLanguage("eng");
        tess.setVariable("tessedit_char_whitelist", "0123456789+-=*");
        tess.setVariable("user_defined_dpi", "96");
        tess.setPageSegMode(ITessAPI.TessPageSegMode.PSM_SINGLE_LINE);

        try {
            String text = tess.doOCR(new File(processedPath));
            System.out.println("✅ Extracted text: " + text.trim());
        } catch (TesseractException e) {
            e.printStackTrace();
        }

        driver.quit();
    }
}
