package images;

import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class CompareTwoImages {

    public static void main(String[] args) throws Exception {

        // 🧩 Provide image file paths here
        String baselinePath = "C:\\Users\\User\\OneDrive\\Pictures\\FireflinkBug\\base.png";
        String newPath = "C:\\Users\\User\\OneDrive\\Pictures\\FireflinkBug\\compare.png";
        String diffPath = "difference.png";

        // 🟢 Load both images
        BufferedImage baselineImage = ImageIO.read(new File(baselinePath));
        BufferedImage newImage = ImageIO.read(new File(newPath));

        // 🧠 Compare both
        ImageDiffer imgDiff = new ImageDiffer();
        ImageDiff diff = imgDiff.makeDiff(baselineImage, newImage);

        // 🧾 Check if there are differences
        if (diff.hasDiff()) {
            System.out.println("❌ Images are different!");
            // Save highlighted difference image
            ImageIO.write(diff.getMarkedImage(), "PNG", new File(diffPath));
            System.out.println("🖼️ Difference image saved at: " + diffPath);
        } else {
            System.out.println("✅ Images are identical!");
        }
    }
}
