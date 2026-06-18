package Hospital.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class Reception extends JFrame {

    Reception() {
        super("Reception - Hospital Management System");

        JPanel buttonBar = new JPanel();
        buttonBar.setLayout(null);
        buttonBar.setBounds(5, 5, 1525, 150);
        add(buttonBar);

        JPanel content = new JPanel();
        content.setLayout(null);
        content.setBounds(5, 160, 1525, 670);
        add(content);

        JLabel label = new JLabel(IconLoader.loadIcon("icon/logo1png.png", 450, 100));
        label.setBounds(1500, 0, 250, 400);
        buttonBar.add(label);

        JLabel label1 = new JLabel(IconLoader.loadIcon("icon/amb.png", 300, 250));
        label1.setBounds(780, 30, 500, 100);
        buttonBar.add(label1);

        JLabel label3 = new JLabel(IconLoader.loadIcon("icon/M.jpg", 1980, 920));
        label3.setBounds(0, 0, 1270, 520);
        content.add(label3);

        String[] labels = {
            "Add New Patient", "Room", "Department",
            "Employee Info", "Patient Info", "Patient Discharge",
            "Update Patient Details", "Hospital Ambulance", "Search Room",
            "Logout"
        };

        ActionListener[] actions = {
            e -> new New_Patient(),
            e -> new Room(),
            e -> new Department(),
            e -> new Employee_Info(),
            e -> new All_Patient_Info(),
            e -> new Patient_Discharge(),
            e -> new Patient_Update(),
            e -> new Ambulance(),
            e -> new SearchRoom(),
            e -> { dispose(); new Login(); }
        };

        int x = 10, y = 10;
        for (int i = 0; i < labels.length; i++) {
            JButton btn = new JButton(labels[i]);
            btn.setBounds(x, y, 150, 35);
            btn.setFont(new Font("Times New Roman", Font.BOLD, 12));
            btn.setBackground(Color.WHITE);
            btn.addActionListener(actions[i]);
            buttonBar.add(btn);
            if (i == 2 || i == 5 || i == 8) {
                x += 160;
                y = 10;
            } else {
                y += 40;
            }
        }

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setSize(1920, 1080);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Reception());
    }
}
