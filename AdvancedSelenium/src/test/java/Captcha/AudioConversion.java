package Captcha;

import org.vosk.Model;
import org.vosk.Recognizer;
import org.vosk.LibVosk;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class AudioConversion {

    public static void main(String[] args) throws Exception {
        // Initialize Vosk native library
//        LibVosk.setLogLevel(0);

        // Load your Vosk model (make sure model folder is downloaded, e.g., "model-small-en-us-0.15")
        try (Model model = new Model("C:\\Users\\User\\Downloads\\vosk-model-small-en-us-0.15\\vosk-model-small-en-us-0.15")) {

            // Path to your converted WAV file
            File wavFile = new File("C:\\Users\\User\\Downloads\\captcha_8944f6314a05d3d28c01fcee87bdd0b7.wav");

            // Get audio input stream from file
            try (AudioInputStream ais = AudioSystem.getAudioInputStream(wavFile)) {
            	
            	

                // Ensure audio is in PCM 16kHz mono
                AudioFormat targetFormat = new AudioFormat(16000, 16, 1, true, false);
                AudioInputStream din = AudioSystem.getAudioInputStream(targetFormat, ais);
                
                String grammarJson ="["
                	    + "\"A\",\"B\",\"C\",\"D\",\"E\",\"F\",\"G\",\"H\",\"I\",\"J\","
                	    + "\"K\",\"L\",\"M\",\"N\",\"O\",\"P\",\"Q\",\"R\",\"S\",\"T\","
                	    + "\"U\",\"V\",\"W\",\"X\",\"Y\",\"Z\","
                	    + "\"see\",\"bee\",\"you\",\"oh\",\"are\",\"why\",\"dee\",\"pee\",\"jay\",\"el\",\"em\",\"en\",\"ti\",\"cue\",\"vee\",\"doubleyou\",\"ex\",\"zed\",\"ics\","
                	    + "\"0\",\"1\",\"2\",\"3\",\"4\",\"5\",\"6\",\"7\",\"8\",\"9\","
                	    + "\"zero\",\"one\",\"two\",\"three\",\"four\",\"five\",\"six\",\"seven\",\"eight\",\"nine\""
                	    + "]";

                // Initialize recognizer
                Recognizer recognizer = new Recognizer(model, 16000 ,grammarJson);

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
