
package gui;

import javax.swing.*;
import java.awt.*;
import models.*;

public class RegisterPage extends JFrame {

    public RegisterPage() {
        setTitle("Register");
        setSize(500, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color bg = new Color(28,28,30);
        Color fg = Color.WHITE;

        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(BorderFactory.createEmptyBorder(16,16,16,16));
        root.setBackground(bg);
        setContentPane(root);

        Icon regIcon = UIManager.getIcon("FileView.directoryIcon");
        JLabel header = new JLabel("  Create an Account");
        header.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.setHorizontalAlignment(SwingConstants.CENTER);
        header.setBorder(BorderFactory.createEmptyBorder(6,6,12,6));
        header.setForeground(fg);
        header.setIcon(regIcon);
        root.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userLabel.setForeground(fg);
        gbc.gridx = 0; gbc.gridy = 0;
        form.add(userLabel, gbc);

        JTextField userField = new JTextField();
        userField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userField.setBackground(new Color(60,63,65));
        userField.setForeground(fg);
        userField.setCaretColor(Color.WHITE);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        form.add(userField, gbc);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passLabel.setForeground(fg);
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        form.add(passLabel, gbc);

        JPasswordField passField = new JPasswordField();
        passField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passField.setBackground(new Color(60,63,65));
        passField.setForeground(fg);
        passField.setCaretColor(Color.WHITE);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        form.add(passField, gbc);

        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        roleLabel.setForeground(fg);
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        form.add(roleLabel, gbc);

        JComboBox<String> role = new JComboBox<>(new String[]{"Job Seeker","Employer"});
        role.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        role.setBackground(new Color(60,63,65));
        role.setForeground(fg);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0;
        form.add(role, gbc);

        root.add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        buttons.setOpaque(false);
        JButton registerBtn = new JButton("Register");
        stylePrimary(registerBtn);
        registerBtn.setPreferredSize(new Dimension(120,36));
        JButton cancelBtn = new JButton("Cancel");
        styleSecondary(cancelBtn);
        cancelBtn.setPreferredSize(new Dimension(100,36));
        buttons.add(registerBtn);
        buttons.add(cancelBtn);
        root.add(buttons, BorderLayout.SOUTH);

        registerBtn.addActionListener(e -> {
            String user = userField.getText().trim();
            String pass = new String(passField.getPassword());
            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter username and password.");
                return;
            }

            if (role.getSelectedItem().equals("Job Seeker"))
                JobDatabase.users.add(new JobSeeker(user, pass));
            else
                JobDatabase.users.add(new Employer(user, pass));

            JOptionPane.showMessageDialog(this, "Registered!");
            dispose();
            new MainMenu();
        });

        cancelBtn.addActionListener(e -> {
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
