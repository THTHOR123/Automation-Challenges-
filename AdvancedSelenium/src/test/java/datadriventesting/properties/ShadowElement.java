package datadriventesting.properties;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowElement {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://cronberry.com/");
		
		
		SearchContext sDOM = driver.findElement(By.tagName("static-header")).getShadowRoot();
		sDOM.findElement(By.className("btn-primary")).click();
	}
}
