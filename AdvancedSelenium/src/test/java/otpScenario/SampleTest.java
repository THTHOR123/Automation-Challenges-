package otpScenario;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import jakarta.mail.*;
import jakarta.mail.internet.MimeMultipart;
import jakarta.mail.search.AndTerm;
import jakarta.mail.search.ComparisonTerm;
import jakarta.mail.search.ReceivedDateTerm;
import jakarta.mail.search.SubjectTerm;
import jakarta.mail.search.*;
public class SampleTest {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://www.zomato.com/bangalore/delivery");

        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//A[.='Log in']")))).click();

        Actions act = new Actions(driver);
        driver.switchTo().frame("auth-login-ui");

        WebElement emailBTN = wait.until(ExpectedConditions
                .visibilityOf(driver.findElement(By.xpath("//div[@aria-label='Continue with Email']"))));
        act.moveToElement(emailBTN).click().perform();

        driver.findElement(By.xpath("//section[@label='Email']/descendant::input"))
                .sendKeys("jtushar426@gmail.com");

        driver.findElement(By.xpath("//span[contains(text(),'Send One Time Password')]/ancestor::button")).click();

        // ---------------------------------------------------------------
        // UPDATED GMAIL FETCH LOGIC: Poll + today's messages only
        // ---------------------------------------------------------------

        String host = "imap.gmail.com";
        String username = "jtushar426@gmail.com";
        String password = "lpic xvuf pwng vfyn"; // Gmail app password
        String subjectKeyword = "Log in to Zomato";
        String htmlFilePath = "C:\\Workspace\\AdvancedSelenium\\AdvancedSelenium\\HTML\\zomato.html";

        String otp = null;

        try {
            otp = waitForOtpEmail(host, username, password, subjectKeyword, htmlFilePath, 60);
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (otp == null) {
            System.out.println("❌ OTP mail not found today. Exiting.");
            driver.quit();
            return;
        }

        System.out.println("✅ OTP Found: " + otp);

        // ---------------------------------------------------------------
        // Continue Selenium Logic — Enter OTP into Zomato
        // ---------------------------------------------------------------

        Set<String> windows = driver.getWindowHandles();
        for (String id : windows) {
            driver.switchTo().window(id);
            if (driver.getCurrentUrl().toLowerCase().contains("zomato")) {
                break;
            }
        }

        driver.switchTo().frame("auth-login-ui");
        List<WebElement> inputs = driver.findElements(By.xpath("//input[@inputmode='text']"));

        int i = 0;
        for (WebElement ele : inputs) {
            String inputChar = otp.substring(i, i + 1);
            ele.sendKeys(inputChar);
            i++;
        }

        System.out.println("🎯 OTP entered successfully!");
        Thread.sleep(Duration.ofSeconds(20));
        driver.quit();
    }

    // ----------------------------------------------------------------
    // 🧠 Wait for OTP email (poll every 10 sec, only today's emails)
    // ----------------------------------------------------------------
    private static String waitForOtpEmail(String host, String username, String password, String subjectKeyword,
            String htmlPath, int maxWaitSeconds)
            throws Exception {

        Properties props = new Properties();
        props.put("mail.store.protocol", "imaps");
        props.put("mail.imaps.ssl.trust", "*");

        Session session = Session.getInstance(props);
        Store store = session.getStore("imaps");
        store.connect(host, username, password);

        Folder inbox = store.getFolder("INBOX");

        Date todayStart = getStartOfToday();
        ReceivedDateTerm dateFilter = new ReceivedDateTerm(ComparisonTerm.GE, todayStart);
        SubjectTerm subjectFilter = new SubjectTerm(subjectKeyword);
        SearchTerm searchTerm = new AndTerm(dateFilter, subjectFilter);

        int elapsed = 0;
        String otp = null;

        while (elapsed < maxWaitSeconds) {
            inbox.open(Folder.READ_ONLY);
            Message[] messages = inbox.search(searchTerm);

            if (messages.length > 0) {
                Arrays.sort(messages, Comparator.comparing(SampleTest::safeReceivedDate).reversed());
                Message latestMsg = messages[0];
                String content = getTextFromMessage(latestMsg);
                otp = extractOtp(content);

                if (otp != null) {
                    saveHtmlToFile(content, htmlPath);
                    System.out.println("📩 Found latest OTP mail at: " + latestMsg.getReceivedDate());
                    break;
                }
            }

            inbox.close(false);
            Thread.sleep(10000); // poll every 10 seconds
            elapsed += 10;
            System.out.println("⏳ Waiting for OTP email... " + elapsed + "s elapsed");
        }

        store.close();
        return otp;
    }

    // ----------------------------------------------------------------
    // 🔹 Helper: Get start of today (00:00:00)
    // ----------------------------------------------------------------
    private static Date getStartOfToday() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    // ----------------------------------------------------------------
    // 🔹 Helper: Extract OTP (4–8 digits)
    // ----------------------------------------------------------------
    private static String extractOtp(String text) {
        Pattern pattern = Pattern.compile("\\b(\\d{4,8})\\b");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    // ----------------------------------------------------------------
    // 🔹 Helper: Get safe received date
    // ----------------------------------------------------------------
    private static Date safeReceivedDate(Message msg) {
        try {
            return msg.getReceivedDate() != null ? msg.getReceivedDate() : new Date(0);
        } catch (Exception e) {
            return new Date(0);
        }
    }

    // ----------------------------------------------------------------
    // 🔹 Helper: Extract text/HTML content
    // ----------------------------------------------------------------
    private static String getTextFromMessage(Message message) throws Exception {
        Object content = message.getContent();
        if (content instanceof String) {
            return (String) content;
        } else if (content instanceof MimeMultipart) {
            return getTextFromMimeMultipart((MimeMultipart) content);
        }
        return null;
    }

    private static String getTextFromMimeMultipart(MimeMultipart mimeMultipart)
            throws MessagingException, java.io.IOException {
        StringBuilder result = new StringBuilder();
        int count = mimeMultipart.getCount();
        for (int i = 0; i < count; i++) {
            BodyPart bodyPart = mimeMultipart.getBodyPart(i);
            Object content = bodyPart.getContent();
            if (bodyPart.isMimeType("text/plain")) {
                result.append(content.toString());
            } else if (bodyPart.isMimeType("text/html")) {
                result.append(content.toString());
            } else if (content instanceof MimeMultipart) {
                result.append(getTextFromMimeMultipart((MimeMultipart) content));
            }
        }
        return result.toString();
    }

    // ----------------------------------------------------------------
    // 🔹 Helper: Save HTML for debugging
    // ----------------------------------------------------------------
    private static void saveHtmlToFile(String htmlContent, String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(new File(filePath)))) {
            writer.write(htmlContent);
            System.out.println("📁 Saved HTML mail at: " + filePath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
