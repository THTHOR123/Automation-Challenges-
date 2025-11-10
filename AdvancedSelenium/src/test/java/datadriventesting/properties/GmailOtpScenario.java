package datadriventesting.properties;

import java.io.FileWriter;
import java.time.Duration;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import jakarta.mail.Folder;
import jakarta.mail.Message;
import jakarta.mail.Session;
import jakarta.mail.Store;

public class GmailOtpScenario {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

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

		String host = "imap.gmail.com";
		String username = "jtushar426@gmail.com";
		String password = "ndeq bqjv tfzb qsrk";
		String subjectKeyword = "Log in to Zomato";

		try {
			Properties props = new Properties();
			props.put("mail.store.protocol", "imaps");
			props.put("mail.imaps.ssl.trust", "*");

			Session session = Session.getInstance(props);

			Store store = session.getStore("imaps");
			store.connect(host, username, password);

			Folder inbox = store.getFolder("INBOX");
			inbox.open(Folder.READ_ONLY);

			Message[] message = inbox.getMessages();
			System.out.println(message.length);

			for (int i = message.length - 1; i > 0; i--) {
				Message msg = message[i];
				String subj = msg.getSubject();

				System.out.println(subj);

				if (subj != null && subj.toLowerCase().contains(subjectKeyword.toLowerCase())) {

					Object content = msg.getContent();
					String htmlResult = (String) content;
					FileWriter writer = new FileWriter(
							"C:\\Workspace\\AdvancedSelenium\\AdvancedSelenium\\HTML\\zomato.html");
					writer.write(htmlResult);
					writer.flush();
					writer.close();
					break;

				}
			}

			System.out.println("Passed");
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e);
		}
		
		driver.switchTo().newWindow(WindowType.TAB);

		driver.get("C:\\Workspace\\AdvancedSelenium\\AdvancedSelenium\\HTML\\zomato.html");
		
		String otp = driver.findElement(By.xpath("//div[@class='otp_div']/p[@class='otp_text']")).getText();
		
		
		Set<String> windows = driver.getWindowHandles();
		
		for(String id:windows) {
			driver.switchTo().window(id);
			if(driver.getCurrentUrl().toLowerCase().contains("zomato".toLowerCase())) {
				break;
			}
		}
		
		driver.switchTo().frame("auth-login-ui");
		
		List<WebElement> inputs = driver.findElements(By.xpath("//input[@inputmode='text']"));
		
		int i=0;
		
		for(WebElement ele:inputs) {
			String input = otp.substring(i, i+1);
			ele.sendKeys(input);
			i++;
		}

	}
}
