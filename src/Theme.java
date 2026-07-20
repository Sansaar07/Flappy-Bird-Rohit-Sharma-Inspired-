import java.awt.image.BufferedImage;
import javax.sound.sampled.Clip;

public class Theme {
    String name;
    BufferedImage birdImg, pipeImg, bgImg;
    Clip bgMusic;
    Clip hitSound;

    Theme(String name, BufferedImage birdImg, BufferedImage pipeImg, BufferedImage bgImg, Clip bgMusic, Clip hitSound) {
        this.name = name;
        this.birdImg = birdImg;
        this.pipeImg = pipeImg;
        this.bgImg = bgImg;
        this.bgMusic = bgMusic;
        this.hitSound = hitSound;
    }
}