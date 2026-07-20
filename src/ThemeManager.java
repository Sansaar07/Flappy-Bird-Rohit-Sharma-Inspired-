import javax.imageio.ImageIO;
import javax.sound.sampled.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.*;

    public class ThemeManager {
    List<String> themeNames = List.of("classic", "space", "forest");
    int currentIndex = 0;
    Theme currentTheme;
    String basePath = "C:/Users/Sanskaar Mohanty/OneDrive/Documents/Flappy Bird/resources/themes/";

    ThemeManager() {
        loadTheme(themeNames.get(currentIndex));
    }

    void loadTheme(String name) {
        try {
            System.out.println("Working Directory = " + System.getProperty("user.dir"));
            String folder = basePath + name + "/";
            System.out.println("Folder: " + folder);
            File birdFile = new File(folder + "bird.png");
            System.out.println(birdFile.getAbsolutePath());
            System.out.println("Bird exists: " + birdFile.exists());
            BufferedImage bird = ImageIO.read(birdFile);

            File pipeFile = new File(folder + "pipe.png");
            System.out.println(pipeFile.getAbsolutePath());
            System.out.println("Pipe exists: " + pipeFile.exists());
            BufferedImage pipe = ImageIO.read(pipeFile);

            File bgFile = new File(folder + "bg.png");
            System.out.println(bgFile.getAbsolutePath());
            System.out.println("BG exists: " + bgFile.exists());
            BufferedImage bg = ImageIO.read(bgFile);
            System.out.println("Bird exists: " + birdFile.exists());
            System.out.println("Pipe exists: " + pipeFile.exists());
            System.out.println("BG exists: " + bgFile.exists());

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(new File(folder + "bgm.wav"));
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            
            AudioInputStream hitStream = AudioSystem.getAudioInputStream(new File(folder + "hit.wav"));
            Clip hitClip = AudioSystem.getClip();
            hitClip.open(hitStream);

            if (currentTheme != null && currentTheme.bgMusic != null) {
                currentTheme.bgMusic.stop();
                currentTheme.bgMusic.close();
            }

            currentTheme = new Theme(name, bird, pipe, bg, clip, hitClip);
            clip.setFramePosition(0);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void nextTheme() {
        currentIndex = (currentIndex + 1) % themeNames.size();
        loadTheme(themeNames.get(currentIndex));
    }

    Theme getCurrentTheme() {
        return currentTheme;
    }
}