package gui;

import javax.swing.*;

public class AdminDashboard extends JFrame {

    JButton btnUsers;
    JButton btnLogout;


    public AdminDashboard() {


        setTitle("Admin Dashboard");
        setSize(400,300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



        JLabel title = new JLabel("Cyber Security Admin Panel");

        title.setBounds(100,40,250,30);

        add(title);



        btnUsers = new JButton("View Users");

        btnUsers.setBounds(120,100,150,35);

        add(btnUsers);



        btnLogout = new JButton("Logout");

        btnLogout.setBounds(120,160,150,35);

        add(btnLogout);



        btnUsers.addActionListener(e -> {

            new ViewUsers();

        });



        btnLogout.addActionListener(e -> {

            dispose();

            new AdminLogin();

        });



        setVisible(true);

    }

}