package gui;

import javax.swing.*;

public class About extends JFrame {

    public About() {

        setTitle("About");
        setSize(450,300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("Cyber Security Awareness App");
        title.setBounds(90,20,250,30);
        title.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 18));
        add(title);

        JLabel l1 = new JLabel("Version : 1.0");
        l1.setBounds(50,70,300,25);
        add(l1);

        JLabel l2 = new JLabel("Developed Using Java Swing + MySQL");
        l2.setBounds(50,100,300,25);
        add(l2);

        JLabel l3 = new JLabel("Purpose : Create Cyber Security Awareness");
        l3.setBounds(50,130,350,25);
        add(l3);

        JLabel l4 = new JLabel("© 2026 Cyber Security Project");
        l4.setBounds(50,180,300,25);
        add(l4);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}