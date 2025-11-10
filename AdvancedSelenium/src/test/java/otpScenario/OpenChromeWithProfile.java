package otpScenario;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OpenChromeWithProfile {

	public static void main(String[] args) throws Exception {
		
		
		
		
		ChromeOptions options = new ChromeOptions();
		
		options.addArguments("--user-data-dir=C:\\SeleniumProfiles\\TestProfiles");
		
		options.addArguments("--profile-directory=Default");
		
		options.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		
		driver.get("https://www.zomato.com/bangalore/delivery");

		
		
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//A[.='Log in']")))).click();
		
		Actions act = new Actions(driver);
		driver.switchTo().frame("auth-login-ui");
		
		
		WebElement emailBTN = wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//div[@aria-label='Continue with Email']"))));
		act.moveToElement(emailBTN).click().perform();

		driver.findElement(By.xpath("//section[@label='Email']/descendant::input")).sendKeys("jtushar426@gmail.com");

		driver.findElement(By.xpath("//span[contains(text(),'Send One Time Password')]/ancestor::button")).click();
		
		
		
		
		driver.get("https://mail.google.com/mail/u/0/?tab=rm&ogbl#inbox");
		
		
		
	}
	
	
	
}
