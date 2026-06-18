package Hospital.Management.System;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

public class Patient_Discharge extends JFrame {

    private JLabel roomLabel, inTimeLabel;
    private JComboBox<String> patientCombo;

    Patient_Discharge() {
        super("Patient Discharge");

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 590, 390);
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);
        add(panel);

        JLabel title = new JLabel("Checkout");
        title.setFont(new Font("Times New Roman", Font.BOLD, 20));
        title.setBounds(150, 20, 100, 12);
        title.setForeground(Color.BLACK);
        panel.add(title);

        JLabel idLabel = new JLabel("Customer ID :");
        idLabel.setFont(new Font("Times New Roman", Font.BOLD, 15));
        idLabel.setBounds(10, 80, 100, 12);
        idLabel.setForeground(Color.BLACK);
        panel.add(idLabel);

        patientCombo = new JComboBox<>();
        patientCombo.setBounds(200, 80, 150, 25);
        panel.add(patientCombo);

        String loadSql = "SELECT number FROM Patient_Info";
        try (Connection c = conn.getConnection();
             PreparedStatement ps = c.prepareStatement(loadSql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                patientCombo.addItem(rs.getString("number"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel roomTitle = new JLabel("Room No :");
        roomTitle.setFont(new Font("Times New Roman", Font.BOLD, 15));
        roomTitle.setBounds(10, 120, 100, 12);
        roomTitle.setForeground(Color.BLACK);
        panel.add(roomTitle);

        roomLabel = new JLabel("");
        roomLabel.setFont(new Font("Times New Roman", Font.BOLD, 15));
        roomLabel.setBounds(200, 120, 100, 12);
        roomLabel.setForeground(Color.BLACK);
        panel.add(roomLabel);

        JLabel inTimeTitle = new JLabel("In Time :");
        inTimeTitle.setFont(new Font("Times New Roman", Font.BOLD, 15));
        inTimeTitle.setBounds(10, 160, 230, 12);
        inTimeTitle.setForeground(Color.BLACK);
        panel.add(inTimeTitle);

        inTimeLabel = new JLabel();
        inTimeLabel.setFont(new Font("Times New Roman", Font.BOLD, 15));
        inTimeLabel.setBounds(200, 160, 230, 12);
        inTimeLabel.setForeground(Color.BLACK);
        panel.add(inTimeLabel);

        JLabel outTimeTitle = new JLabel("Out Time :");
        outTimeTitle.setFont(new Font("Times New Roman", Font.BOLD, 15));
        outTimeTitle.setBounds(10, 200, 100, 12);
        outTimeTitle.setForeground(Color.BLACK);
        panel.add(outTimeTitle);

        JLabel outTimeLabel = new JLabel("" + new Date());
        outTimeLabel.setFont(new Font("Times New Roman", Font.BOLD, 15));
        outTimeLabel.setBounds(200, 200, 230, 17);
        outTimeLabel.setForeground(Color.BLACK);
        panel.add(outTimeLabel);

        JButton dischargeBtn = new JButton("Discharge");
        dischargeBtn.setBounds(150, 300, 120, 30);
        dischargeBtn.setFont(new Font("Times New Roman", Font.BOLD, 15));
        dischargeBtn.setBackground(Color.WHITE);
        dischargeBtn.setForeground(Color.BLACK);
        panel.add(dischargeBtn);
        dischargeBtn.addActionListener(e -> {
            String patientId = (String) patientCombo.getSelectedItem();
            String room = roomLabel.getText();
            if (patientId == null || room.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select a patient and check details first.");
                return;
            }
            String deleteSql = "DELETE FROM Patient_Info WHERE Number = ?";
            String updateRoomSql = "UPDATE Room SET Availability = 'Available' WHERE Room_No = ?";
            try (Connection c = conn.getConnection()) {
                c.setAutoCommit(false);
                try (PreparedStatement ps1 = c.prepareStatement(deleteSql)) {
                    ps1.setString(1, patientId);
                    ps1.executeUpdate();
                    try (PreparedStatement ps2 = c.prepareStatement(updateRoomSql)) {
                        ps2.setString(1, room);
                        ps2.executeUpdate();
                    }
                    c.commit();
                    JOptionPane.showMessageDialog(this, "Discharged Successfully");
                    dispose();
                } catch (Exception ex) {
                    c.rollback();
                    throw ex;
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error discharging patient: " + ex.getMessage());
            }
        });

        JButton checkBtn = new JButton("Check");
        checkBtn.setBounds(280, 300, 120, 30);
        checkBtn.setFont(new Font("Times New Roman", Font.BOLD, 15));
        checkBtn.setBackground(Color.WHITE);
        checkBtn.setForeground(Color.BLACK);
        panel.add(checkBtn);
        checkBtn.addActionListener(e -> {
            String patientId = (String) patientCombo.getSelectedItem();
            if (patientId == null) return;
            String sql = "SELECT * FROM Patient_Info WHERE number = ?";
            try (Connection c = conn.getConnection();
                 PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, patientId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        roomLabel.setText(rs.getString("Room"));
                        inTimeLabel.setText(rs.getString("Time"));
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(410, 300, 120, 30);
        backBtn.setFont(new Font("Times New Roman", Font.BOLD, 15));
        backBtn.setBackground(Color.WHITE);
        backBtn.setForeground(Color.BLACK);
        backBtn.addActionListener(e -> dispose());
        panel.add(backBtn);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(800, 400);
        setLayout(null);
        setVisible(true);
        setLocation(400, 200);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Patient_Discharge());
    }
}
