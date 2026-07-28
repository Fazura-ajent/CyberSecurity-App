package gui;

import javax.swing.*;

import dao.AdminDAO;

public class AdminLogin extends JFrame {

    JTextField txtUsername;
    JPasswordField txtPassword;
    JButton btnLogin;


    public AdminLogin() {

        setTitle("Admin Login");
        setSize(400,300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);



        JLabel lblUsername = new JLabel("Username");
        lblUsername.setBounds(50,50,100,25);
        add(lblUsername);


        txtUsername = new JTextField();
        txtUsername.setBounds(150,50,180,25);
        add(txtUsername);



        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(50,100,100,25);
        add(lblPassword);


        txtPassword = new JPasswordField();
        txtPassword.setBounds(150,100,180,25);
        add(txtPassword);



        btnLogin = new JButton("Login");
        btnLogin.setBounds(140,160,100,35);
        add(btnLogin);



        btnLogin.addActionListener(e -> {


            String username = txtUsername.getText();

            String password = String.valueOf(
                txtPassword.getPassword()
            );


            AdminDAO dao = new AdminDAO();


            if(dao.loginAdmin(username, password)) {


                JOptionPane.showMessageDialog(
                    null,
                    "Admin Login Successful"
                );


                dispose();

                new AdminDashboard();


            }
            else {


                JOptionPane.showMessageDialog(
                    null,
                    "Invalid Admin Login"
                );

            }


        });



        setVisible(true);

    }

}