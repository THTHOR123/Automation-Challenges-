package Captcha;

import java.io.*;
import java.util.Base64;
import java.time.Duration;
import javax.sound.sampled.*;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.vosk.Model;
import org.vosk.Recognizer;

public class AudioConversionwithDownload {

	public static void main(String[] args) throws Exception {
		
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://captcha.com/demos/features/captcha-demo.aspx?utm_source=chatgpt.com");

        // Find the audio link element
        WebElement element = driver.findElement(By.id("demoCaptcha_SoundLink"));

        // Fetch audio as Base64 using JavaScript in browser context
        String base64Audio = (String) ((JavascriptExecutor) driver).executeAsyncScript(
            "var url = arguments[0];" +
            "var callback = arguments[1];" +
            "fetch(url).then(response => response.arrayBuffer())" +
            ".then(buffer => {" +
            "  var binary = '';" +
            "  var bytes = new Uint8Array(buffer);" +
            "  for (var i = 0; i < bytes.byteLength; i++) {" +
            "    binary += String.fromCharCode(bytes[i]);" +
            "  }" +
            "  callback(btoa(binary));" +
            "});",
            element.getAttribute("href")
        );

        // Decode Base64 to MP3 bytes
        byte[] mp3Bytes = Base64.getDecoder().decode(base64Audio);

        // Save temporary MP3
        File tempMp3 = new File("C:\\Users\\User\\Downloads\\temp_audio.mp3");
        try (FileOutputStream fos = new FileOutputStream(tempMp3)) {
            fos.write(mp3Bytes);
        }

        // Convert MP3 -> WAV 16kHz Mono 16-bit PCM
        File wavFile = new File("C:\\Users\\User\\Downloads\\captcha_audio.wav");

        AudioInputStream mp3Stream = AudioSystem.getAudioInputStream(tempMp3);
        AudioFormat baseFormat = mp3Stream.getFormat();

        // Target format: PCM_SIGNED, 16 kHz, mono, 16-bit
        AudioFormat targetFormat = new AudioFormat(
                AudioFormat.Encoding.PCM_SIGNED,
                16000, // 16 kHz
                16,    // 16-bit
                1,     // mono
                2,     // frame size = channels * 16bit/8
                16000, // frame rate
                false  // little endian
        );

        AudioInputStream convertedStream = AudioSystem.getAudioInputStream(targetFormat, mp3Stream);
        AudioSystem.write(convertedStream, AudioFileFormat.Type.WAVE, wavFile);

        // Clean up
        mp3Stream.close();
        convertedStream.close();
        tempMp3.delete(); // delete temporary mp3

        System.out.println("Audio downloaded and converted to WAV at: " + wavFile.getAbsolutePath());
        
        

//        driver.quit();
        
        try (Model model = new Model("C:\\Users\\User\\Downloads\\vosk-model-en-us-0.22\\vosk-model-en-us-0.22")) {

            // Path to your converted WAV file
//            File wavFile = new File("C:\\Users\\User\\Downloads\\captcha_8944f6314a05d3d28c01fcee87bdd0b7.wav");

            // Get audio input stream from file
            try (AudioInputStream ais = AudioSystem.getAudioInputStream(wavFile)) {
            	
            	

                // Ensure audio is in PCM 16kHz mono
//                AudioFormat targetFormat1 = new AudioFormat(16000, 16, 1, true, false);
                AudioInputStream din = AudioSystem.getAudioInputStream(targetFormat, ais);
                
//                String grammarJson ="["
//                	    + "\"A\",\"B\",\"C\",\"D\",\"E\",\"F\",\"G\",\"H\",\"I\",\"J\","
//                	    + "\"K\",\"L\",\"M\",\"N\",\"O\",\"P\",\"Q\",\"R\",\"S\",\"T\","
//                	    + "\"U\",\"V\",\"W\",\"X\",\"Y\",\"Z\","
//                	    + "\"see\",\"bee\",\"you\",\"oh\",\"are\",\"why\",\"dee\",\"pee\",\"jay\",\"el\",\"em\",\"en\",\"ti\",\"cue\",\"vee\",\"doubleyou\",\"ex\",\"zed\",\"ics\","
//                	    + "\"0\",\"1\",\"2\",\"3\",\"4\",\"5\",\"6\",\"7\",\"8\",\"9\","
//                	    + "\"zero\",\"one\",\"two\",\"three\",\"four\",\"five\",\"six\",\"seven\",\"eight\",\"nine\""
//                	    + "]";

                // Initialize recognizer
//                Recognizer recognizer = new Recognizer(model, 16000 ,grammarJson);
                
                Recognizer recognizer = new Recognizer(model, 16000);
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = din.read(buffer)) != -1) {
                    if (recognizer.acceptWaveForm(buffer, bytesRead)) {
                        System.out.println(recognizer.getResult());
                    }
                }

                // Print final result
                System.out.println(recognizer.getFinalResult());
            }
        }
	}
}
