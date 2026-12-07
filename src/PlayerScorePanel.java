import javax.swing.*;
import java.awt.*;

public class PlayerScorePanel extends JPanel {
    public PlayerScorePanel(String username, long score) {
        this.setBackground(Color.RED);
        this.setLayout(new BorderLayout());
        this.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        this.setPreferredSize(new Dimension(300, 35));
        this.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));

        JLabel playerLabel = new JLabel(username);
        JLabel scoreLabel = new JLabel(String.valueOf(score));

        this.add(playerLabel, BorderLayout.WEST);
        this.add(scoreLabel, BorderLayout.EAST);
    }
}
