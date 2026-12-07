import javax.swing.*;
import java.awt.*;

public class LeaderboardPanel extends JPanel {
    public LeaderboardPanel() {
        this.setBackground(Color.BLUE);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        this.add(Box.createVerticalStrut(20));

        this.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        JLabel title = new JLabel("LEADERBOARD");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        this.add(title);
        this.add(Box.createVerticalStrut(15));
        this.add(new PlayerScorePanel("Player 1", 1200));
        this.add(Box.createVerticalStrut(5));
        this.add(new PlayerScorePanel("Player 2", 950));
    }
}
