import javax.swing.*;
import java.awt.*;

public class Mainmenu extends JPanel {

    public Mainmenu(JFrame frame, GamePanel gamePanel) {

        setLayout(new GridBagLayout());
        setBackground(new Color(30, 30, 30));
        setPreferredSize(new Dimension(400, 600));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("FLAPPY DELUXE");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(Color.WHITE);

        JButton play = new JButton("Play");
        JButton themes = new JButton("Themes");
        JButton highScore = new JButton("High Score");
        JButton exit = new JButton("Exit");

        play.setFont(new Font("Arial", Font.BOLD, 20));
        themes.setFont(new Font("Arial", Font.BOLD, 20));
        highScore.setFont(new Font("Arial", Font.BOLD, 20));
        exit.setFont(new Font("Arial", Font.BOLD, 20));

        gbc.gridy = 0;
        add(title, gbc);

        gbc.gridy = 1;
        add(play, gbc);

        gbc.gridy = 2;
        add(themes, gbc);

        gbc.gridy = 3;
        add(highScore, gbc);

        gbc.gridy = 4;
        add(exit, gbc);

        play.addActionListener(e -> {
            frame.setContentPane(gamePanel);
            frame.revalidate();
            frame.repaint();
            gamePanel.requestFocusInWindow();
            gamePanel.startGame();
        });

        themes.addActionListener(e ->
                JOptionPane.showMessageDialog(frame,
                        "Theme menu coming soon!"));

        highScore.addActionListener(e ->
                JOptionPane.showMessageDialog(frame,
                        "High Score feature coming soon!"));

        exit.addActionListener(e -> System.exit(0));
    }
}
