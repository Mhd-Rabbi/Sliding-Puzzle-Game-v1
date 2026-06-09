import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    JTextField user;
    JPasswordField pass;

    static final Color BG = new Color(18, 18, 30);
    static final Color PANEL = new Color(28, 28, 45);
    static final Color ACCENT = new Color(99, 102, 241);
    static final Color TEXT = new Color(236, 236, 255);
    static final Color SUBTEXT = new Color(150, 150, 180);

    public LoginFrame() {
        setTitle("Sliding Puzzle — Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);

        Font titleFont = new Font("Segoe UI", Font.BOLD, 26);
        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font inputFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font btnFont   = new Font("Segoe UI", Font.BOLD, 14);

        JLabel title = new JLabel("🧩 PUZZLE GAME");
        title.setFont(titleFont);
        title.setForeground(ACCENT);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(title, gbc);

        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(labelFont);
        userLabel.setForeground(SUBTEXT);
        gbc.gridwidth = 1; gbc.gridx = 0; gbc.gridy = 1;
        add(userLabel, gbc);

        user = new JTextField(15);
        user.setFont(inputFont);
        user.setBackground(PANEL);
        user.setForeground(TEXT);
        user.setCaretColor(TEXT);
        user.setBorder(BorderFactory.createLineBorder(ACCENT, 1));
        gbc.gridx = 1;
        add(user, gbc);

        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(labelFont);
        passLabel.setForeground(SUBTEXT);
        gbc.gridx = 0; gbc.gridy = 2;
        add(passLabel, gbc);

        pass = new JPasswordField(15);
        pass.setFont(inputFont);
        pass.setBackground(PANEL);
        pass.setForeground(TEXT);
        pass.setCaretColor(TEXT);
        pass.setBorder(BorderFactory.createLineBorder(ACCENT, 1));
        gbc.gridx = 1;
        add(pass, gbc);

        JButton login = makeButton("Login", ACCENT, Color.WHITE, btnFont);
        JButton reg   = makeButton("Register", PANEL, SUBTEXT, btnFont);

        gbc.gridx = 0; gbc.gridy = 3;
        add(login, gbc);
        gbc.gridx = 1;
        add(reg, gbc);

        login.addActionListener(e -> {
            User u = AuthManager.login(user.getText(), new String(pass.getPassword()));
            if (u != null) {
                JOptionPane.showMessageDialog(this, "✅ Welcome, " + u.username + "!");
                new MenuFrame(u);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Wrong username or password!");
            }
        });

        reg.addActionListener(e -> {
            new RegisterFrame();
            dispose();
        });

        setVisible(true);
    }

    static JButton makeButton(String text, Color bg, Color fg, Font f) {
        JButton b = new JButton(text);
        b.setFont(f);
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setOpaque(true);
        return b;
    }
}