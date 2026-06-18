package Hospital.Management.System;



import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SearchRoom extends JFrame {

    private JComboBox<String> choice;
    private JTable table;

    SearchRoom() {
        super("Search Room");

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 690, 490);
        panel.setLayout(null);
        add(panel);

        JLabel forLabel = new JLabel("Search For Room");
        forLabel.setBounds(250, 11, 186, 31);
        forLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        panel.add(forLabel);

        JLabel status = new JLabel("Status :");
        status.setBounds(70, 70, 80, 20);
        status.setFont(new Font("Times New Roman", Font.BOLD, 14));
        panel.add(status);

        choice = new JComboBox<>(new String[]{"Available", "Occupied"});
        choice.setBounds(170, 70, 120, 20);
        panel.add(choice);

        table = new JTable();
        table.setBounds(0, 100, 680, 300);
        panel.add(table);

        String loadSql = "SELECT * FROM Room";
        try (Connection c = conn.getConnection();
             PreparedStatement ps = c.prepareStatement(loadSql);
             ResultSet rs = ps.executeQuery()) {
            table.setModel(TableUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JButton searchBtn = new JButton("Search");
        searchBtn.setBounds(200, 420, 120, 25);
        panel.add(searchBtn);
        searchBtn.addActionListener(e -> {
            String sql = "SELECT * FROM Room WHERE Availability = ?";
            try (Connection c = conn.getConnection();
                 PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, (String) choice.getSelectedItem());
                try (ResultSet rs = ps.executeQuery()) {
                    table.setModel(TableUtils.resultSetToTableModel(rs));
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(380, 420, 120, 25);
        backBtn.addActionListener(e -> dispose());
        panel.add(backBtn);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(700, 500);
        setLayout(null);
        setLocation(250, 50);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SearchRoom());
    }
}
