package Hospital.Management.System;



import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class All_Patient_Info extends JFrame {

    All_Patient_Info() {
        super("All Patient Information");

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 990, 590);
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setBounds(10, 40, 900, 450);
        table.setBackground(Color.WHITE);
        table.setForeground(Color.BLACK);
        table.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        panel.add(table);

        String[] headers = {"ID", "Number", "Name", "Gender", "Disease", "Room", "Time", "Deposit"};
        int[] xPositions = {31, 151, 271, 381, 491, 601, 721, 826};
        for (int i = 0; i < headers.length; i++) {
            JLabel l = new JLabel(headers[i]);
            l.setBounds(xPositions[i], 11, 100, 14);
            l.setFont(new Font("Times New Roman", Font.BOLD, 14));
            panel.add(l);
        }

        String sql = "SELECT * FROM Patient_info";
        try (Connection c = conn.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            table.setModel(TableUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading patient data: " + e.getMessage());
        }

        JButton b1 = new JButton("Back");
        b1.setBounds(430, 500, 90, 40);
        b1.setFont(new Font("Times New Roman", Font.BOLD, 14));
        b1.addActionListener(e -> dispose());
        panel.add(b1);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(1000, 600);
        setLayout(null);
        setLocation(130, 50);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new All_Patient_Info());
    }
}
