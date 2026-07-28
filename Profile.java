package gui;

import javax.swing.*;

public class Profile extends JFrame {

    JLabel title;
    JLabel nameLabel;
    JLabel emailLabel;


    public Profile(String name, String email) {


        setTitle("User Profile");

        setSize(400,300);

        setLayout(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);



        title = new JLabel("User Profile");

        title.setBounds(150,30,150,30);

        add(title);



        nameLabel = new JLabel("Name : " + name);

        nameLabel.setBounds(80,90,250,30);

        add(nameLabel);



        emailLabel = new JLabel("Email : " + email);

        emailLabel.setBounds(80,130,250,30);

        add(emailLabel);



        setVisible(true);

    }

}