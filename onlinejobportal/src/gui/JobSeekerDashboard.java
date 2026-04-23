
package gui;

import javax.swing.*;
import java.awt.*;
import models.*;

public class JobSeekerDashboard extends JFrame {

    public JobSeekerDashboard() {
        setTitle("Available Jobs");
        setSize(700, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color bg = new Color(28,28,30);
        Color fg = Color.WHITE;

        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        root.setBackground(bg);
        setContentPane(root);

        Icon listIcon = UIManager.getIcon("FileView.fileIcon");
        JLabel header = new JLabel("  Jobs You Can Apply For");
        header.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.setHorizontalAlignment(SwingConstants.CENTER);
        header.setBorder(BorderFactory.createEmptyBorder(6,6,10,6));
        header.setForeground(fg);
        header.setIcon(listIcon);
        root.add(header, BorderLayout.NORTH);

        String[] cols = {"Title", "Company", "Location"};
        String[][] data = new String[JobDatabase.jobs.size()][3];
        for (int i=0;i<JobDatabase.jobs.size();i++){
            Job j = JobDatabase.jobs.get(i);
            data[i][0]=j.getTitle();
            data[i][1]=j.getCompany();
            data[i][2]=j.getLocation();
        }

        JTable table = new JTable(data, cols);
        table.setFillsViewportHeight(true);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setBackground(new Color(44,47,51));
        table.setForeground(fg);
        table.setSelectionBackground(new Color(60,120,216));
        table.setGridColor(new Color(60,63,65));
        JScrollPane sp = new JScrollPane(table);
        sp.getViewport().setBackground(new Color(44,47,51));
        root.add(sp, BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.setOpaque(false);
        JButton refresh = new JButton("Refresh");
        styleSecondary(refresh);
        refresh.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        refresh.setFocusPainted(false);
        JButton logout = new JButton("Logout");
        styleSecondary(logout);
        logout.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        logout.setFocusPainted(false);
        south.add(refresh);
        south.add(logout);
        root.add(south, BorderLayout.SOUTH);

        refresh.addActionListener(e -> {
            dispose();
            new JobSeekerDashboard();
        });

        logout.addActionListener(e -> {
            dispose();
            new MainMenu();
        });

        setVisible(true);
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
