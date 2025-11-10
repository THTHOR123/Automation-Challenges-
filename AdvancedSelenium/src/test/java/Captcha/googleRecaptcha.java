package Captcha;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class googleRecaptcha {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		options.addExtensions(new File("C:\\Users\\User\\Downloads\\busterCaptcha.crx"));
		options.setBrowserVersion("130");
		
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.google.com/recaptcha/api2/demo?utm_source=chatgpt.com");
		
		WebElement captcha = driver.findElement(By.xpath("//iframe[@title='reCAPTCHA']"));
		
		driver.switchTo().frame(captcha);
		
		driver.findElement(By.xpath("//span[@id='recaptcha-anchor']")).click();
		
		driver.switchTo().defaultContent();
		
		WebElement frame2 = driver.findElement(By.xpath("//iframe[@title='recaptcha challenge expires in two minutes']"));
		
		driver.switchTo().frame(frame2);
		
//		driver.findElement(By.xpath("//button[@id='recaptcha-audio-button']")).click();
		
		Actions act = new Actions(driver);
		
		WebElement handbutton = driver.findElement(By.id("recaptcha-liveness-button"));
		
		act.moveToElement(handbutton, 43, 0).click().perform();
	}
}
