package otpScenario;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.Properties;

import jakarta.mail.BodyPart;
import jakarta.mail.Folder;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Store;
import jakarta.mail.internet.MimeMultipart;
import jakarta.mail.internet.ParseException;
import jakarta.mail.search.AndTerm;
import jakarta.mail.search.ComparisonTerm;
import jakarta.mail.search.ReceivedDateTerm;
import jakarta.mail.search.SearchTerm;
import jakarta.mail.search.SubjectTerm;

public class Imap {

	
	 /**
     * Connects to Gmail and fetches the latest mail (by time) with matching subject.
     * Works with date-only input (dd/MM/yyyy).
	 * @throws Exception 
     */
    public static File getLatestMailBody(String email, String appPwd, String formattedDate, int bufferTime,
            String subject) throws MessagingException, ParseException, IOException, InterruptedException, Exception {

        // 🕐 Parse date-only input and set time to 00:00:00
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        Date dateOnly = dateFormat.parse(formattedDate);

        // Convert to start of the given day (midnight)
        Calendar cal = Calendar.getInstance();
        cal.setTime(dateOnly);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        Date startDate = cal.getTime();

        // 🔧 Setup Gmail IMAP properties
        Properties props = System.getProperties();
        props.put("mail.store.protocol", "imap");
        props.put("mail.imap.host", "imap.gmail.com");
        props.put("mail.imap.port", "993");
        props.put("mail.imap.ssl.enable", "true");

        Session session = Session.getInstance(props);
        Store store = session.getStore("imaps");
        store.connect("imap.gmail.com", email, appPwd);

        File mailHtmlFile=null;
		for (int i = 0; i < bufferTime; i += 10) {
            System.out.println("⏳ Checking for new mail... " + i + " seconds elapsed");

            Folder inbox = store.getFolder("INBOX");
            inbox.open(Folder.READ_ONLY);

            // Search mails with subject and received date >= start of given day
            ReceivedDateTerm rdt = new ReceivedDateTerm(ComparisonTerm.GE, startDate);
            SubjectTerm subTerm = new SubjectTerm(subject);
            SearchTerm finalTerms = new AndTerm(rdt, subTerm);

            Message[] msgs = inbox.search(finalTerms);

            if (msgs.length > 0) {
                // ✅ Sort latest-first by received date
                Arrays.sort(msgs, Comparator.comparing(Imap::safeReceivedDate).reversed());

                Message latestMsg = msgs[0]; // latest message
                System.out.println("📩 Found latest mail dated: " + latestMsg.getReceivedDate());

                Object content = latestMsg.getContent();
                if (content instanceof String) {
                    mailHtmlFile = generateHtmlFile((String) content);
                } else if (content instanceof MimeMultipart) {
                    mailHtmlFile = extractHtmlFromMultipart((MimeMultipart) content);
                }

                inbox.close(false);
                break; // stop once latest mail found
            }

            inbox.close(false);
            Thread.sleep(10000); // wait 10s before next attempt
        }

        store.close();
        return mailHtmlFile;
    }

    /** Safely returns message received date */
    private static Date safeReceivedDate(Message msg) {
        try {
            return msg.getReceivedDate() != null ? msg.getReceivedDate() : new Date(0);
        } catch (Exception e) {
            return new Date(0);
        }
    }

    /** Extract HTML part from multipart email */
    private static File extractHtmlFromMultipart(MimeMultipart multipart) throws MessagingException, IOException {
        for (int j = 0; j < multipart.getCount(); j++) {
            BodyPart bodyPart = multipart.getBodyPart(j);
            if (bodyPart.isMimeType("text/html")) {
                String htmlContent = (String) bodyPart.getContent();
                return generateHtmlFile(htmlContent);
            } else if (bodyPart.getContent() instanceof MimeMultipart) {
                return extractHtmlFromMultipart((MimeMultipart) bodyPart.getContent());
            }
        }
        return null;
    }

    /** Save HTML content as temporary file */
    public static File generateHtmlFile(String htmlContent) {
        String tempDir = System.getProperty("java.io.tmpdir");
        String fileName = "generated_html_" + System.currentTimeMillis() + ".html";
        File htmlFile = new File(tempDir, fileName);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(htmlFile))) {
            writer.write(htmlContent);
            return htmlFile;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
