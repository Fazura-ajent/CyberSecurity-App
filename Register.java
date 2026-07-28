package gui;

import javax.swing.*;
import java.awt.event.*;

import model.User;
import dao.UserDAO;

public class Register extends JFrame {

    JLabel lblName, lblEmail, lblPassword;
    JTextField txtName, txtEmail;
    JPasswordField txtPassword;
    JButton btnRegister;

    public Register() {

        setTitle("Cyber Security - User Registration");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblName = new JLabel("Name");
        lblName.setBounds(40, 30, 100, 25);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(150, 30, 180, 25);
        add(txtName);

        lblEmail = new JLabel("Email");
        lblEmail.setBounds(40, 70, 100, 25);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(150, 70, 180, 25);
        add(txtEmail);

        lblPassword = new JLabel("Password");
        lblPassword.setBounds(40, 110, 100, 25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(150, 110, 180, 25);
        add(txtPassword);

        btnRegister = new JButton("Register");
        btnRegister.setBounds(130, 170, 120, 35);
        add(btnRegister);

        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String name = txtName.getText();
                String email = txtEmail.getText();
                String password = String.valueOf(txtPassword.getPassword());

                User user = new User(name, email, password);

                UserDAO dao = new UserDAO();

                if (dao.registerUser(user)) {
                    JOptionPane.showMessageDialog(null, "Registration Successful");

                    txtName.setText("");
                    txtEmail.setText("");
                    txtPassword.setText("");

                } else {
                    JOptionPane.showMessageDialog(null, "Registration Failed");
                }
            }
        });

        setVisible(true);
    }
}