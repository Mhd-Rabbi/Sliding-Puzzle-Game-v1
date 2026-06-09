import javax.swing.*;
import java.awt.*;

public class MenuFrame extends JFrame {

    public MenuFrame(User u) {
        setTitle("Sliding Puzzle");
        setSize(380, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(LoginFrame.BG);
        setLayout(new BorderLayout(10, 10));

        Font titleFont = new Font("Segoe UI", Font.BOLD, 22);
        Font subFont   = new Font("Segoe UI", Font.PLAIN, 13);
        Font btnFont   = new Font("Segoe UI", Font.BOLD, 16);

        JPanel top = new JPanel();
        top.setBackground(LoginFrame.BG);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        JLabel titleLabel = new JLabel("Sliding Puzzle Game");
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(LoginFrame.ACCENT);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        String playerTitle = u.level >= 100 ? "LEGEND" :
                             u.level >= 50  ? "Master" :
                             u.level >= 25  ? "Expert" :
                             u.level >= 10  ? "Pro" :
                             u.level >= 5   ? "Rising Star" : "Beginner";

        JLabel userLabel = new JLabel(
            "User: " + u.username +
            "  |  Lv." + u.level +
            " " + playerTitle +
            "  |  Coins: " + u.coins);
        userLabel.setFont(subFont);
        userLabel.setForeground(LoginFrame.SUBTEXT);
        userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JProgressBar xpBar = new JProgressBar(0, 100);
        xpBar.setValue(u.xp);
        xpBar.setStringPainted(true);
        xpBar.setString("XP: " + u.xp + "/100");
        xpBar.setForeground(LoginFrame.ACCENT);
        xpBar.setBackground(new Color(25, 25, 40));
        xpBar.setFont(new Font("Segoe UI", Font.BOLD, 11));
        xpBar.setMaximumSize(new Dimension(300, 18));
        xpBar.setAlignmentX(Component.CENTER_ALIGNMENT);

        top.add(titleLabel);
        top.add(Box.createVerticalStrut(6));
        top.add(userLabel);
        top.add(Box.createVerticalStrut(6));
        top.add(xpBar);

        add(top, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(LoginFrame.BG);
        btnPanel.setLayout(new GridLayout(4, 1, 10, 10));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 20, 40));

        JButton easy    = LoginFrame.makeButton("Easy  (3x3)",
            new Color(34, 197, 94), Color.WHITE, btnFont);
        JButton med     = LoginFrame.makeButton("Medium (4x4)",
            new Color(234, 179, 8), Color.WHITE, btnFont);
        JButton hard    = LoginFrame.makeButton("Hard  (5x5)",
            new Color(239, 68, 68), Color.WHITE, btnFont);
        JButton profile = LoginFrame.makeButton("Profile",
            new Color(99, 102, 241), Color.WHITE, btnFont);

        easy.setPreferredSize(new Dimension(0, 55));
        med.setPreferredSize(new Dimension(0, 55));
        hard.setPreferredSize(new Dimension(0, 55));
        profile.setPreferredSize(new Dimension(0, 55));

        easy.addActionListener(e    -> { new GameFrame(u, 1); dispose(); });
        med.addActionListener(e     -> { new GameFrame(u, 2); dispose(); });
        hard.addActionListener(e    -> { new GameFrame(u, 3); dispose(); });
        profile.addActionListener(e -> { new ProfileFrame(u); });

        btnPanel.add(easy);
        btnPanel.add(med);
        btnPanel.add(hard);
        btnPanel.add(profile);

        add(btnPanel, BorderLayout.CENTER);

        setVisible(true);
    }
}