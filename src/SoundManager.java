import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import java.io.IOException;
import java.net.URL;

public class SoundManager {
    public static Clip backgroundMusicClip;
    public static boolean soundEnabled = true; // Mặc định bật âm thanh

    public static void playSound(String soundPath) {
        try {
            URL url = SoundManager.class.getResource(soundPath);
            if (url == null) {
                System.err.println("File not found: " + soundPath);
                return;
            }
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(url);
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void playBackgroundMusic(String path) {
        try {
            URL soundURL = SoundManager.class.getResource(path);
            if (soundURL == null) {
                System.err.println("Không tìm thấy file âm thanh: " + path);
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundURL);
            backgroundMusicClip = AudioSystem.getClip();
            backgroundMusicClip.open(audioStream);
            backgroundMusicClip.loop(Clip.LOOP_CONTINUOUSLY);
            backgroundMusicClip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }
    public static void setSoundEnabled(boolean enabled) {
        soundEnabled = enabled;
        if (backgroundMusicClip != null) {
            if (enabled) {
                backgroundMusicClip.start();
            } else {
                backgroundMusicClip.stop();
            }
        }
    }
    public static void stopBackgroundMusic() {
        if (backgroundMusicClip != null && backgroundMusicClip.isRunning()) {
            backgroundMusicClip.stop();
        }
    }

    public static boolean isSoundEnabled() {
        return soundEnabled;
    }
}
