import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Bird {
    int x = 100, y = 300;
    int width = 40, height = 40;
    double velocity = 0;
    double gravity = 0.5;
    double jumpForce = -8;
    BufferedImage sprite;

    void update() {
        velocity += gravity;
        y += velocity;
    }

    void jump() {
        velocity = jumpForce;
    }

    Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}