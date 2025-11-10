package datadriventesting.properties;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class CompareTwoImages {
	
	public static void main(String[] args) throws Exception {
		
		BufferedImage img1 = ImageIO.read(new File("C:\\Workspace\\AdvancedSelenium\\AdvancedSelenium\\Images\\img1.PNG"));
		BufferedImage img2 = ImageIO.read(new File("C:\\Users\\User\\Pictures\\img1changed.png"));
		
		if(img1.getWidth()!=img2.getWidth() || img1.getHeight()!=img2.getHeight()) {
			System.out.println("Images have different dimensions");
			return;
		}
		
		
		int width = img1.getWidth();
		int height = img1.getHeight();
		
		BufferedImage diffImg = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
		int diffCount=0;
		int totalPixel = width*height;
		
		for(int y=0;y<height;y++) {
			
			for(int x=0;x<width;x++) {
				int rgb1 = img1.getRGB(x, y);
				int rgb2 = img2.getRGB(x, y);
				
				if(rgb1==rgb2) {
					diffImg.setRGB(x, y, rgb2);
				}
				else {
					diffImg.setRGB(x, y, new Color(255, 0, 0).getRGB());

					diffCount++;
				}
			}
		}
		
		File output = new File("C:\\Workspace\\AdvancedSelenium\\AdvancedSelenium\\Images\\diff_Output.png");
		ImageIO.write(diffImg, "png", output);
		
		double confidence = ((double)(totalPixel - diffCount)/totalPixel)*100.0;
		
		System.out.println(confidence);
		
	}

}
