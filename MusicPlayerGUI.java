import java.io.File;
import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import javax.swing.*;
import java.awt.*;

public class MusicPlayerGUI {
    static Clip clip;
    static AudioInputStream audioStream;
    static File[] songs;
    static int currentSong = 0;

    public static void main(String[] args) {
        File folder = new File("songs");
        songs = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".wav"));

        if (songs == null || songs.length == 0) {
            JOptionPane.showMessageDialog(null, "No .wav songs found in songs folder.");
            return;
        }

        loadSong(songs[currentSong]);

        JFrame frame = new JFrame("Music Player");

        JLabel songLabel = new JLabel("Now loaded: " + songs[currentSong].getName());

        JButton playButton = new JButton("Play");
        JButton stopButton = new JButton("Stop");
        JButton resetButton = new JButton("Reset");
        JButton nextButton = new JButton("Next");
        JButton previousButton = new JButton("Previous");

        playButton.addActionListener(e -> {
            clip.start();
        });

        stopButton.addActionListener(e -> {
            clip.stop();
        });

        resetButton.addActionListener(e -> {
            clip.setMicrosecondPosition(0);
        });

        nextButton.addActionListener(e -> {
            currentSong++;

            if (currentSong >= songs.length) {
                currentSong = 0;
            }

            loadSong(songs[currentSong]);
            songLabel.setText("Now loaded: " + songs[currentSong].getName());
            clip.start();
        });

        previousButton.addActionListener(e -> {
            currentSong--;

            if (currentSong < 0) {
                currentSong = songs.length - 1;
            }

            loadSong(songs[currentSong]);
            songLabel.setText("Now loaded: " + songs[currentSong].getName());
            clip.start();
        });

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        panel.add(songLabel);
        panel.add(playButton);
        panel.add(stopButton);
        panel.add(resetButton);
        panel.add(previousButton);
        panel.add(nextButton);

        frame.add(panel);

        frame.setSize(500, 180);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public static void loadSong(File song) {
        try {
            if (clip != null) {
                clip.close();
            }

            audioStream = AudioSystem.getAudioInputStream(song);
            clip = AudioSystem.getClip();
            clip.open(audioStream);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            JOptionPane.showMessageDialog(null, "Could not load song.");
        }
    }
}