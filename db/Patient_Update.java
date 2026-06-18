package Hospital.Management.System;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Patient_Update extends JFrame {

    private JComboBox<String> nameCombo;
    private JTextField roomField, timeField, depositField, pendingField;

    Patient_Update() {
        super("Update Patient Details");

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 940, 490);
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);
        add(panel);

        JLabel label = new JLabel(IconLoader.loadIcon("icon/updated.png", 300, 300));
        label.setBounds(450, 1, 300, 300);
        panel.add(label);

        JLabel title = new JLabel("Update Patient Details");
        title.setBounds(124, 11, 222, 25);
        title.setFont(new Font("Times New Roman", Font.BOLD, 20));
        panel.add(title);

        JLabel nameLabel = new JLabel("Name : ");
        nameLabel.setBounds(25, 88, 56, 14);
        nameLabel.setFont(new Font("Times New Roman", Font.BOLD, 15));
        panel.add(nameLabel);

        nameCombo = new JComboBox<>();
        nameCombo.setBounds(220, 85, 200, 25);
        panel.add(nameCombo);

        String loadSql = "SELECT Name FROM Patient_Info";
        try (Connection c = conn.getConnection();
             PreparedStatement ps = c.prepareStatement(loadSql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                nameCombo.addItem(rs.getString("Name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel roomLabel = new JLabel("Room :");
        roomLabel.setBounds(25, 128, 56, 14);
        roomLabel.setFont(new Font("Times New Roman", Font.BOLD, 15));
        panel.add(roomLabel);

        roomField = new JTextField();
        roomField.setBounds(220, 129, 200, 20);
        panel.add(roomField);

        JLabel timeLabel = new JLabel("In Time :");
        timeLabel.setBounds(25, 168, 78, 14);
        timeLabel.setFont(new Font("Times New Roman", Font.BOLD, 15));
        panel.add(timeLabel);

        timeField = new JTextField();
        timeField.setBounds(220, 169, 200, 20);
        panel.add(timeField);

        JLabel depositLabel = new JLabel("Amount Paid (Rs) :");
        depositLabel.setBounds(25, 208, 140, 14);
        depositLabel.setFont(new Font("Times New Roman", Font.BOLD, 15));
        panel.add(depositLabel);

        depositField = new JTextField();
        depositField.setBounds(220, 208, 200, 20);
        panel.add(depositField);

        JLabel pendingLabel = new JLabel("Pending Amount (Rs) :");
        pendingLabel.setBounds(25, 248, 160, 14);
        pendingLabel.setFont(new Font("Times New Roman", Font.BOLD, 15));
        panel.add(pendingLabel);

        pendingField = new JTextField();
        pendingField.setBounds(220, 248, 200, 20);
        pendingField.setEditable(false);
        panel.add(pendingField);

        JButton checkBtn = new JButton("Check");
        checkBtn.setBounds(220, 275, 100, 25);
        panel.add(checkBtn);
        checkBtn.addActionListener(e -> {
            String name = (String) nameCombo.getSelectedItem();
            if (name == null) return;
            String sql = "SELECT * FROM Patient_Info WHERE Name = ?";
            try (Connection c = conn.getConnection();
                 PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, name);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        roomField.setText(rs.getString("Room"));
                        timeField.setText(rs.getString("Time"));
                        depositField.setText(rs.getString("Deposit"));
                    }
                }
                String roomSql = "SELECT Price FROM Room WHERE Room_No = ?";
                try (PreparedStatement ps2 = c.prepareStatement(roomSql)) {
                    ps2.setString(1, roomField.getText());
                    try (ResultSet rs2 = ps2.executeQuery()) {
                        if (rs2.next()) {
                            int price = Integer.parseInt(rs2.getString("Price"));
                            int paid = Integer.parseInt(depositField.getText());
                            pendingField.setText("" + (price - paid));
                        }
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        JButton updateBtn = new JButton("Update");
        updateBtn.setBounds(220, 325, 100, 25);
        panel.add(updateBtn);
        updateBtn.addActionListener(e -> {
            String name = (String) nameCombo.getSelectedItem();
            String room = roomField.getText().trim();
            String time = timeField.getText().trim();
            String deposit = depositField.getText().trim();

            if (room.isEmpty() || time.isEmpty() || deposit.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.");
                return;
            }

            String sql = "UPDATE Patient_Info SET Room = ?, Time = ?, Deposit = ? WHERE Name = ?";
            try (Connection c = conn.getConnection();
                 PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, room);
                ps.setString(2, time);
                ps.setString(3, deposit);
                ps.setString(4, name);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Patient Details Updated");
                dispose();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error updating patient: " + ex.getMessage());
            }
        });

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(220, 375, 100, 25);
        backBtn.addActionListener(e -> dispose());
        panel.add(backBtn);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(950, 500);
        setLayout(null);
        setLocation(200, 100);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Patient_Update());
    }
}
