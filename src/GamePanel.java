import javax.sound.sampled.Clip;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
    int width = 400, height = 600;
    Bird bird;
    ArrayList<Pipe> pipes;
    Timer timer;
    Random rand = new Random();
    int frameCount = 0;
    int score = 0;
    boolean gameOver = false;
    ThemeManager themeManager;
    boolean hitSoundPlayed = false;

    GamePanel() {
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(this);
        themeManager = new ThemeManager();
        bird = new Bird();
        pipes = new ArrayList<>();
        
    }

    void startGame() {
        timer = new Timer(16, this); 
        timer.start();
    }

    void spawnPipe() {
        int gapY = 50 + rand.nextInt(height - 250);
        pipes.add(new Pipe(width, gapY));
    }

    void checkCollision() {
    Rectangle birdBounds = bird.getBounds();
    boolean hit = false;

    if (bird.y < 0 || bird.y + bird.height > height) hit = true;
    for (Pipe p : pipes) {
        if (birdBounds.intersects(p.getTopBounds()) ||
            birdBounds.intersects(p.getBottomBounds(height))) {
            hit = true;
        }
    }

      if (hit) {
    
    Clip bg = themeManager.getCurrentTheme().bgMusic;
    if (bg != null) {
        bg.stop();
    }

    Clip hitClip = themeManager.getCurrentTheme().hitSound;
    if (hitClip != null) {
        hitClip.setFramePosition(0);
        hitClip.start();
    }
    gameOver = true;
    timer.stop();
    new javax.swing.Timer(300, e -> {
        gameOver = true;
        timer.stop();
        repaint();
        ((Timer) e.getSource()).stop();
    }).start();
    }
    }

    

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            frameCount++;
            bird.update();

            if (frameCount % 90 == 0) spawnPipe();

            for (int i = pipes.size() - 1; i >= 0; i--) {
                Pipe p = pipes.get(i);
                p.update();
                if (!p.scored && p.x + p.width < bird.x) {
                    score++;
                    p.scored = true;
                }
                if (p.offScreen()) pipes.remove(i);
            }

            checkCollision();
        }
        repaint();
    }

    @Override
protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    Theme t = themeManager.getCurrentTheme();

    if (t == null) {
        g.setColor(Color.RED);
        g.drawString("Theme not loaded!", 20, 20);
        return;
    }

    
    g.drawImage(t.bgImg, 0, 0, width, height, null);
    for (Pipe p : pipes) {
        g.drawImage(
                t.pipeImg,
                p.x,
                0,
                p.width,
                p.gapY,
                null);

        g.drawImage(
                t.pipeImg,
                p.x,
                p.gapY + p.gapHeight,
                p.width,
                height - (p.gapY + p.gapHeight),
                null);
    }
    g.drawImage(
            t.birdImg,
            bird.x,
            bird.y,
            bird.width,
            bird.height,
            null);

    g.setColor(Color.WHITE);
    g.setFont(new Font("Arial", Font.BOLD, 24));
    g.drawString("Score : " + score, 10, 30);

    if (gameOver) {
    g.setFont(new Font("Arial", Font.BOLD, 40));
    g.drawString("GAME OVER", 70, height / 2);

    g.setFont(new Font("Arial", Font.PLAIN, 20));
    g.drawString("Press R to Restart", 100, height / 2 + 40);
    if (gameOver) {
    Graphics2D g2 = (Graphics2D) g;

    g2.setColor(new Color(0, 0, 0, 150));
    g2.fillRect(0, 0, width, height);

    g2.setColor(Color.WHITE);
    g2.setFont(new Font("Arial", Font.BOLD, 40));
    g2.drawString("GAME OVER", 70, 220);

    g2.setFont(new Font("Arial", Font.PLAIN, 24));
    g2.drawString("Score: " + score, 140, 270);
    g2.drawString("Press R to Restart", 80, 330);
  }
 }
}

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE && !gameOver) {
            bird.jump();
        }
        if (e.getKeyCode() == KeyEvent.VK_R && gameOver) {
            resetGame();
        }
        if (e.getKeyCode() == KeyEvent.VK_T) {
            themeManager.nextTheme();
        }
    }

   void resetGame() {
    bird = new Bird();
    pipes.clear();
    score = 0;
    frameCount = 0;
    gameOver = false;
    hitSoundPlayed = false;
    timer.restart();
    Clip bg = themeManager.getCurrentTheme().bgMusic;
    if (bg != null) {
    bg.setFramePosition(0);
    bg.loop(Clip.LOOP_CONTINUOUSLY);
}
}

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}