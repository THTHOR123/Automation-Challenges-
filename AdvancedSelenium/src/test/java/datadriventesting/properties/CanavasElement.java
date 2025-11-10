package datadriventesting.properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CanavasElement {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://johnfireflink.github.io/canvasWeb/");

		WebElement canvasEle = driver.findElement(By.id("loginCanvas"));	
		
		Actions act = new Actions(driver);
		
		act.moveToElement(canvasEle).perform();
//		act.moveToElement(canvasEle, 0, -132).click().perform();
		act.moveByOffset(0,-140).click().sendKeys("Admin").perform();
		
		
		act.moveToElement(canvasEle, 0, -80).click().sendKeys("admin123").perform();
		
		act.moveToElement(canvasEle, -10, 0).click().perform();
		

	}
}
