import javax.swing.*;
import java.awt.*;

public class ProfileFrame extends JFrame {

    public ProfileFrame(User u) {

        setTitle("Profile - " + u.username);
        setSize(380, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(LoginFrame.BG);
        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.setBackground(new Color(25, 25, 40));
        top.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));

        JLabel nameLabel = new JLabel("Player: " + u.username);
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        nameLabel.setForeground(LoginFrame.ACCENT);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        String title = u.level >= 100 ? "LEGEND" :
                       u.level >= 50  ? "Master" :
                       u.level >= 25  ? "Expert" :
                       u.level >= 10  ? "Pro" :
                       u.level >= 5   ? "Rising Star" : "Beginner";

        JLabel titleLabel = new JLabel("Rank: " + title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titleLabel.setForeground(new Color(234, 179, 8));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        top.add(nameLabel);
        top.add(Box.createVerticalStrut(5));
        top.add(titleLabel);

        add(top, BorderLayout.NORTH);

        JPanel stats = new JPanel();
        stats.setBackground(LoginFrame.BG);
        stats.setLayout(new GridLayout(7, 1, 0, 8));
        stats.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JPanel xpPanel = new JPanel(new BorderLayout(5, 0));
        xpPanel.setBackground(LoginFrame.BG);

        JLabel xpTitle = new JLabel("Level " + u.level);
        xpTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        xpTitle.setForeground(LoginFrame.TEXT);

        JProgressBar xpBar = new JProgressBar(0, 100);
        xpBar.setValue(u.xp);
        xpBar.setStringPainted(true);
        xpBar.setString(u.xp + "/100 XP");
        xpBar.setForeground(LoginFrame.ACCENT);
        xpBar.setBackground(new Color(25, 25, 40));
        xpBar.setFont(new Font("Segoe UI", Font.BOLD, 11));

        xpPanel.add(xpTitle, BorderLayout.NORTH);
        xpPanel.add(xpBar, BorderLayout.CENTER);

        stats.add(xpPanel);
        stats.add(makeStatRow("Coins",
            String.valueOf(u.coins), new Color(234, 179, 8)));
        stats.add(makeStatRow("Best Time Easy (3x3)",
            u.bestTime3x3 == 0 ? "No record" : formatTime(u.bestTime3x3),
            new Color(34, 197, 94)));
        stats.add(makeStatRow("Best Time Medium (4x4)",
            u.bestTime4x4 == 0 ? "No record" : formatTime(u.bestTime4x4),
            new Color(234, 179, 8)));
        stats.add(makeStatRow("Best Time Hard (5x5)",
            u.bestTime5x5 == 0 ? "No record" : formatTime(u.bestTime5x5),
            new Color(239, 68, 68)));
        stats.add(makeStatRow("Next Reward",
            getNextReward(u.level), new Color(168, 85, 247)));

        add(stats, BorderLayout.CENTER);

        JPanel bot = new JPanel();
        bot.setBackground(LoginFrame.BG);
        bot.setBorder(BorderFactory.createEmptyBorder(0, 30, 15, 30));

        JButton back = LoginFrame.makeButton("Back to Menu",
            LoginFrame.ACCENT, Color.WHITE,
            new Font("Segoe UI", Font.BOLD, 14));
        back.setPreferredSize(new Dimension(300, 40));
        back.addActionListener(e -> dispose());
        bot.add(back);

        add(bot, BorderLayout.SOUTH);

        setVisible(true);
    }

    JPanel makeStatRow(String label, String value, Color valueColor) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBackground(new Color(25, 25, 40));
        row.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));

        JLabel l = new JLabel(label);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        l.setForeground(LoginFrame.SUBTEXT);

        JLabel v = new JLabel(value);
        v.setFont(new Font("Segoe UI", Font.BOLD, 13));
        v.setForeground(valueColor);

        row.add(l, BorderLayout.WEST);
        row.add(v, BorderLayout.EAST);
        return row;
    }

    String getNextReward(int level) {
        if (level < 5)   return "Level 5 - 100 coins";
        if (level < 10)  return "Level 10 - 200 coins";
        if (level < 25)  return "Level 25 - 500 coins";
        if (level < 50)  return "Level 50 - 1000 coins";
        if (level < 100) return "Level 100 - 2000 coins";
        return "MAX LEVEL - LEGEND!";
    }

    String formatTime(int sec) {
        return String.format("%02d:%02d", sec / 60, sec % 60);
    }
}