
package gui;

import java.awt.*;
import javax.swing.*;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("Online Job Portal");
        setSize(420, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Dark root panel
        Color bg = new Color(34,34,38);
        Color panelBg = new Color(44,47,51);
        Color fg = Color.WHITE;
        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(BorderFactory.createEmptyBorder(18,18,18,18));
        root.setBackground(bg);
        setContentPane(root);

        Icon appIcon = UIManager.getIcon("OptionPane.informationIcon");

        JLabel title = new JLabel("  Online Job Portal");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(8,8,16,8));
        title.setForeground(fg);
        title.setIcon(appIcon);
        root.add(title, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setBackground(bg);
        center.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        JButton loginBtn = new JButton("Login");
        stylePrimary(loginBtn);
        loginBtn.setPreferredSize(new Dimension(160,36));
        gbc.gridy = 0;
        center.add(loginBtn, gbc);

        JButton registerBtn = new JButton("Register");
        styleSecondary(registerBtn);
        registerBtn.setPreferredSize(new Dimension(160,36));
        gbc.gridy = 1;
        center.add(registerBtn, gbc);

        root.add(center, BorderLayout.CENTER);

        // JLabel footer = new JLabel("Built with care • Dark theme (no external libs)");
        // footer.setHorizontalAlignment(SwingConstants.CENTER);
        // footer.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        // footer.setBorder(BorderFactory.createEmptyBorder(12,0,0,0));
        // footer.setForeground(new Color(180,180,185));
        // root.add(footer, BorderLayout.SOUTH);

        loginBtn.addActionListener(e -> {
            dispose();
            new LoginPage();
        });

        registerBtn.addActionListener(e -> {
            dispose();
            new RegisterPage();
        });

        setVisible(true);
    }

    private void stylePrimary(JButton b){
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setFocusPainted(false);
        b.setBackground(new Color(60,120,216));
        b.setForeground(Color.WHITE);
        b.setOpaque(true);
        b.setBorder(BorderFactory.createEmptyBorder(8,12,8,12));
    }

    private void styleSecondary(JButton b){
        b.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        b.setFocusPainted(false);
        b.setBackground(new Color(62,64,68));
        b.setForeground(Color.WHITE);
        b.setOpaque(true);
        b.setBorder(BorderFactory.createEmptyBorder(8,12,8,12));
    }
}
