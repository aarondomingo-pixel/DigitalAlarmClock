package sound;

import javax.sound.sampled.*;
import java.io.File;

public class AlarmSound {
    private static Clip clip; // make clip accessible globally

    public static void playSound(String filename) {
        try {
            stopSound(); // stop any existing sound before playing again

            File soundFile = new File(filename);
            if (!soundFile.exists()) {
                System.out.println("Sound file not found: " + filename);
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        } catch (Exception e) {
            System.out.println("Error playing sound: " + e.getMessage());
        }
    }

    public static void stopSound() {
        try {
            if (clip != null && clip.isRunning()) {
                clip.stop();
                clip.close();
            }
        } catch (Exception e) {
            System.out.println("Error stopping sound: " + e.getMessage());
        }
    }
}