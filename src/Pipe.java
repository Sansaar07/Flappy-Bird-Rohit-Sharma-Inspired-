import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Pipe {
    int x, gapY, gapHeight = 150;
    int width = 60;
    int speed = 4;
    boolean scored = false;
    BufferedImage sprite;

    Pipe(int startX, int gapY) {
        this.x = startX;
        this.gapY = gapY;
    }

    void update() {
        x -= speed;
    }

    boolean offScreen() {
        return x + width < 0;
    }

    Rectangle getTopBounds() {
        return new Rectangle(x, 0, width, gapY);
    }

    Rectangle getBottomBounds(int panelHeight) {
        return new Rectangle(x, gapY + gapHeight, width, panelHeight - (gapY + gapHeight));
    }
}