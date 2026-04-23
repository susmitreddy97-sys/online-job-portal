
package gui;

import javax.swing.*;
import java.awt.*;
import models.*;

public class EmployerDashboard extends JFrame {

    public EmployerDashboard() {
        setTitle("Employer Dashboard");
        setSize(560, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color bg = new Color(28,28,30);
        Color fg = Color.WHITE;

        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        root.setBackground(bg);
        setContentPane(root);

        Icon postIcon = UIManager.getIcon("OptionPane.warningIcon");
        JLabel header = new JLabel("  Post a New Job");
        header.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.setHorizontalAlignment(SwingConstants.CENTER);
        header.setBorder(BorderFactory.createEmptyBorder(6,6,10,6));
        header.setForeground(fg);
        header.setIcon(postIcon);
        root.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel t = new JLabel("Job Title:");
        t.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        t.setForeground(fg);
        gbc.gridx = 0; gbc.gridy = 0; form.add(t, gbc);

        JTextField title = new JTextField();
        title.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        title.setBackground(new Color(60,63,65));
        title.setForeground(fg);
        title.setCaretColor(Color.WHITE);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0; form.add(title, gbc);

        JLabel c = new JLabel("Company:");
        c.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        c.setForeground(fg);
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0; form.add(c, gbc);

        JTextField comp = new JTextField();
        comp.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comp.setBackground(new Color(60,63,65));
        comp.setForeground(fg);
        comp.setCaretColor(Color.WHITE);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0; form.add(comp, gbc);

        JLabel l = new JLabel("Location:");
        l.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l.setForeground(fg);
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0; form.add(l, gbc);

        JTextField loc = new JTextField();
        loc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        loc.setBackground(new Color(60,63,65));
        loc.setForeground(fg);
        loc.setCaretColor(Color.WHITE);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0; form.add(loc, gbc);

        root.add(form, BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.setOpaque(false);
        JButton post = new JButton("Post Job");
        stylePrimary(post);
        post.setPreferredSize(new Dimension(120,36));
        JButton back = new JButton("Back");
        styleSecondary(back);
        back.setPreferredSize(new Dimension(100,36));
        south.add(post);
        south.add(back);
        root.add(south, BorderLayout.SOUTH);

        post.addActionListener(e -> {
            if (title.getText().trim().isEmpty() || comp.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter title and company.");
                return;
            }
            JobDatabase.jobs.add(new Job(
                title.getText(), comp.getText(), loc.getText()
            ));
            JOptionPane.showMessageDialog(this, "Job Posted!");
            title.setText(""); comp.setText(""); loc.setText("");
        });

        back.addActionListener(e -> {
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
