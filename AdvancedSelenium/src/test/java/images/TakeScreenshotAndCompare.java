package images;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.time.Duration;

public class TakeScreenshotAndCompare {

    public static void main(String[] args) throws Exception {

        // 🧩 Path to your existing baseline image
        String baselinePath = "C:\\Users\\User\\OneDrive\\Pictures\\FireflinkBug\\base.png";

        // 🧩 Temporary file to store the new screenshot
        File tempScreenshot = Files.createTempFile("current_", ".png").toFile();

        // 🧩 Launch browser
        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // STEP 1️⃣: Open your target page
            driver.get("https://www.example.com");
            Thread.sleep(2000);

            // STEP 2️⃣: Take a new screenshot and store temporarily
            Screenshot current = new AShot().takeScreenshot(driver);
            ImageIO.write(current.getImage(), "PNG", tempScreenshot);
            System.out.println("✅ New screenshot captured at: " + tempScreenshot.getAbsolutePath());

            // STEP 3️⃣: Load both images
            BufferedImage baselineImg = ImageIO.read(new File(baselinePath));
            BufferedImage currentImg = ImageIO.read(tempScreenshot);

            // STEP 4️⃣: Compare both
            ImageDiff diff = new ImageDiffer().makeDiff(baselineImg, currentImg);

            // STEP 5️⃣: Generate difference image if mismatch
            if (diff.hasDiff()) {
                System.out.println("❌ Images are different!");
                File diffFile = new File("difference.png");
                ImageIO.write(diff.getMarkedImage(), "PNG", diffFile);
                System.out.println("🖼️ Difference image saved at: " + diffFile.getAbsolutePath());
            } else {
                System.out.println("✅ Images match perfectly!");
            }

        } finally {
            // STEP 6️⃣: Delete temp screenshot
            if (tempScreenshot.exists()) {
                boolean deleted = tempScreenshot.delete();
                if (deleted) System.out.println("🧹 Temporary screenshot deleted successfully!");
            }
            driver.quit();
        }
    }
}
