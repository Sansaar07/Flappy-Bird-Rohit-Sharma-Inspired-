import javax.swing.*;
import java.awt.*;

public class GameOverPanel extends JPanel {

    public GameOverPanel(JFrame frame, GamePanel gamePanel, int score) {

        setLayout(new GridBagLayout());
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(400, 600));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.gridx = 0;

        JLabel title = new JLabel("GAME OVER");
        title.setForeground(Color.RED);
        title.setFont(new Font("Arial", Font.BOLD, 40));

        JLabel scoreLabel = new JLabel("Score : " + score);
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 25));

        JButton restart = new JButton("Restart");
        JButton menu = new JButton("Main Menu");

        restart.setFont(new Font("Arial", Font.BOLD, 20));
        menu.setFont(new Font("Arial", Font.BOLD, 20));

        gbc.gridy = 0;
        add(title, gbc);

        gbc.gridy = 1;
        add(scoreLabel, gbc);

        gbc.gridy = 2;
        add(restart, gbc);

        gbc.gridy = 3;
        add(menu, gbc);

        restart.addActionListener(e -> {
            gamePanel.resetGame();
            frame.setContentPane(gamePanel);
            frame.revalidate();
            frame.repaint();
            gamePanel.requestFocusInWindow();
        });

        menu.addActionListener(e -> {
            Mainmenu mainMenu = new Mainmenu(frame, gamePanel);
            frame.setContentPane(mainMenu);
            frame.revalidate();
            frame.repaint();
        });
    }
}