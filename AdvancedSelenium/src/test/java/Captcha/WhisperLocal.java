package Captcha;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Map;

public class WhisperLocal {
	
	public static void main(String[] args) throws Exception {
		
		String pythonPath = "C:\\Users\\User\\AppData\\Local\\Programs\\Python\\Python310\\python.exe";
        String audioFile = "C:\\Users\\User\\Downloads\\captcha_audio.wav";

        String[] command = {
                pythonPath,
                "-m", "whisper",
                audioFile,
                "--model", "small",
                "--output_format", "txt"
        };

        ProcessBuilder pb = new ProcessBuilder(command);
        pb.redirectErrorStream(true);

        // Add ffmpeg to PATH for this process
        Map<String, String> env = pb.environment();
        env.put("PATH", env.get("PATH") + ";C:\\Users\\User\\Downloads\\ffmpeg-8.0-full_build\\ffmpeg-8.0-full_build\\bin");

        Process process = pb.start();

        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }

        int exitCode = process.waitFor();
        System.out.println("Process finished with code: " + exitCode);
        System.out.println("Check audio.txt for transcription.");
	}
}
