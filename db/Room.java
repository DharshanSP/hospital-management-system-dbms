package Hospital.Management.System;



import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Room extends JFrame {

    Room() {
        super("Room Information");

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 890, 590);
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);
        add(panel);

        JLabel label = new JLabel(IconLoader.loadIcon("icon/roomm.png", 200, 200));
        label.setBounds(600, 200, 200, 200);
        panel.add(label);

        JTable table = new JTable();
        table.setBounds(10, 120, 500, 400);
        table.setBackground(Color.WHITE);
        panel.add(table);

        String sql = "SELECT * FROM room";
        try (Connection c = conn.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            table.setModel(TableUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading room data: " + e.getMessage());
        }

        String[] headers = {"Room No", "Availability", "Price", "Ward Type"};
        int[] xPositions = {40, 155, 300, 410};
        for (int i = 0; i < headers.length; i++) {
            JLabel l = new JLabel(headers[i]);
            l.setBounds(xPositions[i], 95, 100, 20);
            l.setFont(new Font("Times New Roman", Font.BOLD, 14));
            panel.add(l);
        }

        JButton back = new JButton("Back");
        back.setBounds(600, 480, 200, 40);
        back.setBackground(Color.WHITE);
        back.setForeground(Color.BLACK);
        back.addActionListener(e -> dispose());
        panel.add(back);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(900, 600);
        setLayout(null);
        setLocation(200, 40);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Room());
    }
}
