package Hospital.Management.System;



import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Ambulance extends JFrame {

    Ambulance() {
        super("Ambulance Information");

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 890, 590);
        panel.setLayout(null);
        add(panel);

        JTable table = new JTable();
        table.setBounds(10, 40, 900, 450);
        table.setFont(new Font("Times New Roman", Font.BOLD, 12));
        panel.add(table);

        String sql = "SELECT * FROM Ambulance";
        try (Connection c = conn.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            table.setModel(TableUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading ambulance data: " + e.getMessage());
        }

        String[] headers = {"Name", "Gender", "Car name", "Available", "Location"};
        int[] xPositions = {31, 264, 366, 520, 750};
        for (int i = 0; i < headers.length; i++) {
            JLabel l = new JLabel(headers[i]);
            l.setBounds(xPositions[i], 11, 100, 14);
            l.setFont(new Font("Times New Roman", Font.BOLD, 14));
            panel.add(l);
        }

        JButton button = new JButton("Back");
        button.setBounds(450, 510, 120, 30);
        button.addActionListener(e -> dispose());
        panel.add(button);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(700, 500);
        setLayout(null);
        setLocation(250, 50);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ambulance());
    }
}
