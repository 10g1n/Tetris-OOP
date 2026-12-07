import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        JFrame window = new JFrame("Tetris");
        window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        window.setResizable(false);

        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(1280, 720));

        GamePanel gamePanel = new GamePanel();
        gamePanel.setBounds(0, 0, 1280, 720);

        LeaderboardPanel leaderboardPanel = new LeaderboardPanel();
        leaderboardPanel.setBounds(0, 0, 300, 720);

        layeredPane.add(gamePanel, Integer.valueOf(0));
        layeredPane.add(leaderboardPanel, Integer.valueOf(1));

        window.add(layeredPane);
        window.pack();

        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }
}