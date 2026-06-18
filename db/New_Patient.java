package Hospital.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

public class New_Patient extends JFrame implements ActionListener {

    private JComboBox<String> comboBox;
    private JTextField textFieldNumber, textName, textFieldDisease, textFieldDeposit;
    private JRadioButton r1, r2;
    private JComboBox<String> roomCombo;
    private JLabel dateLabel;
    private JButton b1, b2;

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            String idType = (String) comboBox.getSelectedItem();
            String idNumber = textFieldNumber.getText().trim();
            String name = textName.getText().trim();
            String gender = null;
            if (r1.isSelected()) gender = "Male";
            else if (r2.isSelected()) gender = "Female";
            String disease = textFieldDisease.getText().trim();
            String room = (String) roomCombo.getSelectedItem();
            String date = dateLabel.getText();
            String deposit = textFieldDeposit.getText().trim();

            if (idNumber.isEmpty() || name.isEmpty() || gender == null || disease.isEmpty() || deposit.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double depositAmount;
            try {
                depositAmount = Double.parseDouble(deposit);
                if (depositAmount < 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Deposit must be a valid positive number.", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String insertSql = "INSERT INTO Patient_Info VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            String updateRoomSql = "UPDATE Room SET Availability = 'Occupied' WHERE Room_No = ?";

            try (Connection c = conn.getConnection()) {
                c.setAutoCommit(false);
                try (PreparedStatement ps1 = c.prepareStatement(insertSql)) {
                    ps1.setString(1, idType);
                    ps1.setString(2, idNumber);
                    ps1.setString(3, name);
                    ps1.setString(4, gender);
                    ps1.setString(5, disease);
                    ps1.setString(6, room);
                    ps1.setString(7, date);
                    ps1.setDouble(8, depositAmount);
                    ps1.executeUpdate();

                    try (PreparedStatement ps2 = c.prepareStatement(updateRoomSql)) {
                        ps2.setString(1, room);
                        ps2.executeUpdate();
                    }

                    c.commit();
                    JOptionPane.showMessageDialog(this, "Patient Added Successfully");
                    dispose();
                } catch (Exception ex) {
                    c.rollback();
                    throw ex;
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error adding patient: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            dispose();
        }
    }

    New_Patient() {
        super("New Patient Registration");

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 840, 540);
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        add(panel);

        JLabel label = new JLabel(IconLoader.loadIcon("icon/patient.png", 200, 200));
        label.setBounds(550, 150, 200, 200);
        panel.add(label);

        JLabel labelName = new JLabel("NEW PATIENT FORM");
        labelName.setBounds(118, 11, 260, 53);
        labelName.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        panel.add(labelName);

        JLabel labelID = new JLabel("ID :");
        labelID.setBounds(35, 76, 200, 14);
        labelID.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        labelID.setForeground(Color.BLACK);
        panel.add(labelID);

        comboBox = new JComboBox<>(new String[]{"Aadhaar", "Voter ID", "Driving License"});
        comboBox.setBounds(160, 74, 150, 20);
        comboBox.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        panel.add(comboBox);

        JLabel labelNumber = new JLabel("ID Number :");
        labelNumber.setBounds(35, 126, 200, 14);
        labelNumber.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        labelNumber.setForeground(Color.BLACK);
        panel.add(labelNumber);

        textFieldNumber = new JTextField();
        textFieldNumber.setBounds(160, 124, 150, 20);
        panel.add(textFieldNumber);

        JLabel labelName1 = new JLabel("Name :");
        labelName1.setBounds(35, 176, 200, 14);
        labelName1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        labelName1.setForeground(Color.BLACK);
        panel.add(labelName1);

        textName = new JTextField();
        textName.setBounds(160, 176, 150, 20);
        panel.add(textName);

        JLabel labelGender = new JLabel("Gender :");
        labelGender.setBounds(35, 226, 200, 14);
        labelGender.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        labelGender.setForeground(Color.BLACK);
        panel.add(labelGender);

        ButtonGroup genderGroup = new ButtonGroup();
        r1 = new JRadioButton("Male");
        r1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        r1.setBounds(160, 226, 80, 20);
        r1.setBackground(Color.WHITE);
        genderGroup.add(r1);
        panel.add(r1);

        r2 = new JRadioButton("Female");
        r2.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        r2.setBounds(250, 226, 100, 20);
        r2.setBackground(Color.WHITE);
        genderGroup.add(r2);
        panel.add(r2);

        JLabel labelDisease = new JLabel("Disease :");
        labelDisease.setBounds(35, 276, 200, 14);
        labelDisease.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        labelDisease.setForeground(Color.BLACK);
        panel.add(labelDisease);

        textFieldDisease = new JTextField();
        textFieldDisease.setBounds(160, 276, 150, 20);
        panel.add(textFieldDisease);

        JLabel labelRoom = new JLabel("Room No :");
        labelRoom.setBounds(35, 326, 100, 14);
        labelRoom.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        labelRoom.setForeground(Color.BLACK);
        panel.add(labelRoom);

        roomCombo = new JComboBox<>();
        String roomSql = "SELECT Room_No FROM Room WHERE Availability = 'Available'";
        try (Connection c = conn.getConnection();
             PreparedStatement ps = c.prepareStatement(roomSql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                roomCombo.addItem(rs.getString("Room_No"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        roomCombo.setBounds(160, 326, 190, 20);
        roomCombo.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        roomCombo.setBackground(Color.WHITE);
        panel.add(roomCombo);

        JLabel labelDate = new JLabel("Date :");
        labelDate.setBounds(35, 376, 200, 14);
        labelDate.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        labelDate.setForeground(Color.BLACK);
        panel.add(labelDate);

        dateLabel = new JLabel("" + new Date());
        dateLabel.setBounds(160, 376, 300, 19);
        dateLabel.setForeground(Color.BLACK);
        dateLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        panel.add(dateLabel);

        JLabel labelDeposit = new JLabel("Deposit :");
        labelDeposit.setBounds(35, 426, 200, 22);
        labelDeposit.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        labelDeposit.setForeground(Color.BLACK);
        panel.add(labelDeposit);

        textFieldDeposit = new JTextField();
        textFieldDeposit.setBounds(160, 426, 150, 20);
        panel.add(textFieldDeposit);

        b1 = new JButton("Add Patient");
        b1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        b1.setBounds(160, 466, 150, 30);
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("Cancel");
        b2.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        b2.setBounds(320, 466, 100, 30);
        b2.addActionListener(this);
        panel.add(b2);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(850, 550);
        setLayout(null);
        setLocation(250, 100);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new New_Patient());
    }
}
