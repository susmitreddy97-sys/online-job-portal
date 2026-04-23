
package gui;

import javax.swing.*;
import java.awt.*;
import models.*;

public class LoginPage extends JFrame {

    public LoginPage() {
        setTitle("Login");
        setSize(420, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color bg = new Color(34,34,38);
        Color panelBg = new Color(44,47,51);
        Color fg = Color.WHITE;

        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(BorderFactory.createEmptyBorder(16,16,16,16));
        root.setBackground(bg);
        setContentPane(root);

        Icon loginIcon = UIManager.getIcon("OptionPane.questionIcon");
        JLabel header = new JLabel("  Sign In");
        header.setHorizontalAlignment(SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.setBorder(BorderFactory.createEmptyBorder(6,6,12,6));
        header.setForeground(fg);
        header.setIcon(loginIcon);
        root.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel u = new JLabel("Username:");
        u.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        u.setForeground(fg);
        gbc.gridx = 0; gbc.gridy = 0; form.add(u, gbc);

        JTextField userField = new JTextField();
        userField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userField.setBackground(new Color(60,63,65));
        userField.setForeground(fg);
        userField.setCaretColor(Color.WHITE);
        gbc.gridx = 1; gbc.weightx = 1.0; form.add(userField, gbc);

        JLabel p = new JLabel("Password:");
        p.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        p.setForeground(fg);
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0; form.add(p, gbc);

        JPasswordField passField = new JPasswordField();
        passField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passField.setBackground(new Color(60,63,65));
        passField.setForeground(fg);
        passField.setCaretColor(Color.WHITE);
        gbc.gridx = 1; gbc.weightx = 1.0; form.add(passField, gbc);

        root.add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        buttons.setOpaque(false);
        JButton loginBtn = new JButton("Login");
        stylePrimary(loginBtn);
        loginBtn.setPreferredSize(new Dimension(120,36));
        JButton backBtn = new JButton("Back");
        styleSecondary(backBtn);
        backBtn.setPreferredSize(new Dimension(100,36));
        buttons.add(loginBtn);
        buttons.add(backBtn);
        root.add(buttons, BorderLayout.SOUTH);

        loginBtn.addActionListener(e -> {
            String user = userField.getText().trim();
            String pass = new String(passField.getPassword());

            for (User uobj : JobDatabase.users) {
                if (uobj.getUsername().equals(user) && uobj.getPassword().equals(pass)) {
                    // open relevant dashboard
                    if (uobj instanceof Employer) {
                        dispose();
                        new EmployerDashboard();
                        return;
                    } else {
                        dispose();
                        new JobSeekerDashboard();
                        return;
                    }
                }
            }
            JOptionPane.showMessageDialog(this, "Invalid Credentials!");
        });

        backBtn.addActionListener(e -> {
            dispose();
            new MainMenu();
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
