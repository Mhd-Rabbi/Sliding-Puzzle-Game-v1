import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {

    JTextField user;
    JPasswordField pass;

    public RegisterFrame() {
        setTitle("Sliding Puzzle — Register");
        setSize(400, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(LoginFrame.BG);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);

        Font titleFont = new Font("Segoe UI", Font.BOLD, 22);
        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font inputFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font btnFont   = new Font("Segoe UI", Font.BOLD, 14);

        JLabel title = new JLabel("📝 CREATE ACCOUNT");
        title.setFont(titleFont);
        title.setForeground(LoginFrame.ACCENT);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(title, gbc);

        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(labelFont);
        userLabel.setForeground(LoginFrame.SUBTEXT);
        gbc.gridwidth = 1; gbc.gridx = 0; gbc.gridy = 1;
        add(userLabel, gbc);

        user = new JTextField(15);
        user.setFont(inputFont);
        user.setBackground(LoginFrame.PANEL);
        user.setForeground(LoginFrame.TEXT);
        user.setCaretColor(LoginFrame.TEXT);
        user.setBorder(BorderFactory.createLineBorder(LoginFrame.ACCENT, 1));
        gbc.gridx = 1;
        add(user, gbc);

        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(labelFont);
        passLabel.setForeground(LoginFrame.SUBTEXT);
        gbc.gridx = 0; gbc.gridy = 2;
        add(passLabel, gbc);

        pass = new JPasswordField(15);
        pass.setFont(inputFont);
        pass.setBackground(LoginFrame.PANEL);
        pass.setForeground(LoginFrame.TEXT);
        pass.setCaretColor(LoginFrame.TEXT);
        pass.setBorder(BorderFactory.createLineBorder(LoginFrame.ACCENT, 1));
        gbc.gridx = 1;
        add(pass, gbc);

        JButton btn = LoginFrame.makeButton("Create Account", LoginFrame.ACCENT, Color.WHITE, btnFont);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(btn, gbc);

        btn.addActionListener(e -> {
            String u = user.getText().trim();
            String p = new String(pass.getPassword()).trim();
            if (u.isEmpty() || p.isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠️ Fields cannot be empty!");
                return;
            }
            AuthManager.register(u, p);
            JOptionPane.showMessageDialog(this, "✅ Account Created!");
            new LoginFrame();
            dispose();
        });

        setVisible(true);
    }
}