package Hospital.Management.System;



import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Department extends JFrame {

    Department() {
        super("Department Information");

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 690, 490);
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        add(panel);

        JTable table = new JTable();
        table.setBounds(5, 90, 690, 290);
        table.setFont(new Font("Times New Roman", Font.BOLD, 14));
        table.setBackground(Color.WHITE);
        panel.add(table);

        String sql = "SELECT * FROM department";
        try (Connection c = conn.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            table.setModel(TableUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading department data: " + e.getMessage());
        }

        JLabel deptLabel = new JLabel("Department");
        deptLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        deptLabel.setBounds(150, 50, 100, 30);
        panel.add(deptLabel);

        JLabel phoneLabel = new JLabel("Phone Number");
        phoneLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        phoneLabel.setBounds(450, 50, 100, 30);
        panel.add(phoneLabel);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(300, 400, 80, 20);
        backBtn.setBackground(Color.WHITE);
        backBtn.setForeground(Color.BLACK);
        backBtn.setFont(new Font("Times New Roman", Font.BOLD, 14));
        backBtn.addActionListener(e -> dispose());
        panel.add(backBtn);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(700, 500);
        setLocation(270, 100);
        setLayout(null);
        setBackground(Color.WHITE);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Department());
    }
}
