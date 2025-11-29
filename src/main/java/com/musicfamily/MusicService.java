package com.musicfamily;

import javax.sound.sampled.*;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class MusicService {
    private Map<String, String[]> musicFamilies = new HashMap<>();
    private Map<String, Clip> audioCache = new HashMap<>();

    public MusicService() {
        // Define Families (Scales)
        musicFamilies.put("C Major", new String[]{"C.wav", "D.wav", "E.wav", "F.wav", "G.wav"});
        musicFamilies.put("A Minor", new String[]{"Am.wav", "B.wav", "C.wav", "D.wav", "E.wav"});
        musicFamilies.put("G Major", new String[]{"G.wav", "A.wav", "B.wav", "C.wav", "D.wav"});

        // Preload Audio to avoid lag
        loadAudio("C.wav"); loadAudio("D.wav"); loadAudio("E.wav");
        loadAudio("F.wav"); loadAudio("G.wav"); loadAudio("A.wav");
        loadAudio("B.wav"); loadAudio("Am.wav");
    }

    private void loadAudio(String filename) {
        try {
            URL url = getClass().getResource("/audio/" + filename);
            assert url != null;
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(url);
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            audioCache.put(filename, clip);
        } catch (Exception e) {
            System.err.println("Error loading audio: " + filename);
        }
    }

    public void playNote(String family, int zoneIndex) {
        String[] notes = musicFamilies.get(family);
        if (zoneIndex < notes.length) {
            String noteFile = notes[zoneIndex];
            Clip clip = audioCache.get(noteFile);
            if (clip != null) {
                if (clip.isRunning()) clip.stop(); // Cut off previous sound
                clip.setFramePosition(0); // Rewind
                clip.start();
            }
        }
    }

    public String[] getNotesForFamily(String family) {
        return musicFamilies.get(family);
    }
}