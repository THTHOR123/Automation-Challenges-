package datadriventesting.properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.sikuli.script.Pattern;
import org.sikuli.script.Screen;

public class SikuliPractice {

	public static void main(String[] args) throws Exception {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://johnfireflink.github.io/canvasWeb/");

		Screen screen = new Screen();
		
		Pattern username = new Pattern("C:\\Workspace\\AdvancedSelenium\\AdvancedSelenium\\Images\\username.PNG");
		Pattern password = new Pattern("C:\\Workspace\\AdvancedSelenium\\AdvancedSelenium\\Images\\password.PNG");
		Pattern loginBtn = new Pattern("C:\\Workspace\\AdvancedSelenium\\AdvancedSelenium\\Images\\loginBtn.PNG");
		
		screen.type(username, "Admin");
		
		Thread.sleep(2);
		screen.type(password, "admin123");
		
		Thread.sleep(2);
		screen.click(loginBtn);
		
		Thread.sleep(2);
		
		Pattern yellow = new Pattern("C:\\Workspace\\AdvancedSelenium\\AdvancedSelenium\\Images\\Yellow.PNG");
		Pattern yellowDestination = new Pattern("C:\\Workspace\\AdvancedSelenium\\AdvancedSelenium\\Images\\yellowDestination.PNG");
		
		screen.dragDrop(yellow, yellowDestination);
		
		Pattern green = new Pattern("C:\\Workspace\\AdvancedSelenium\\AdvancedSelenium\\Images\\Green.PNG");
		Pattern greenDestination = new Pattern("C:\\Workspace\\AdvancedSelenium\\AdvancedSelenium\\Images\\greenDestination.PNG");
		screen.dragDrop(green, greenDestination);
	}
}
