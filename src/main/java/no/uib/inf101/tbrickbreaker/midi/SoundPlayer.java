package no.uib.inf101.tbrickbreaker.midi;

import javax.sound.sampled.*;
import java.io.InputStream;
import java.io.BufferedInputStream;

public class SoundPlayer {
    public static void playSound(String resourcePath) {
        new Thread(() -> {
            try {
                InputStream audioSrc = SoundPlayer.class.getResourceAsStream(resourcePath);
                if (audioSrc == null) {
                    return;
                }

                // Buffer den for å gjøre den kompatibel med AudioSystem
                InputStream bufferedIn = new BufferedInputStream(audioSrc);
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(bufferedIn);
                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.start();

            } catch (Exception e) {

            }
        }).start();
    }
}



