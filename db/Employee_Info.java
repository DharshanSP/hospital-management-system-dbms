package Hospital.Management.System;



import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Employee_Info extends JFrame {

    Employee_Info() {
        super("Employee Information");

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 690, 590);
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setBounds(10, 154, 680, 340);
        table.setBackground(Color.WHITE);
        table.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        panel.add(table);

        String[] headers = {"Name", "Age", "Phone No", "Salary", "Email", "Aadhar"};
        int[] xPositions = {45, 165, 255, 385, 490, 600};
        for (int i = 0; i < headers.length; i++) {
            JLabel l = new JLabel(headers[i]);
            l.setBounds(xPositions[i], 126, 70, 20);
            l.setFont(new Font("Times New Roman", Font.BOLD, 15));
            panel.add(l);
        }

        JButton btnNewButton = new JButton("Back");
        btnNewButton.setBounds(300, 500, 80, 30);
        btnNewButton.setBackground(Color.WHITE);
        btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 15));
        btnNewButton.setForeground(Color.BLACK);
        btnNewButton.addActionListener(e -> dispose());
        panel.add(btnNewButton);

        String sql = "SELECT * FROM employee_info";
        try (Connection c = conn.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            table.setModel(TableUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading employee data: " + e.getMessage());
        }

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(700, 500);
        setLocation(300, 60);
        setLayout(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Employee_Info());
    }
}
