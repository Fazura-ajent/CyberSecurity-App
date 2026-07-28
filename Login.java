package gui;

import dao.UserDAO;
import javax.swing.*;

public class Login extends JFrame {

    JLabel lblEmail, lblPassword;
    JTextField txtEmail;
    JPasswordField txtPassword;
    JButton btnLogin, btnRegister;

    public Login() {

        setTitle("User Login");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblEmail = new JLabel("Email");
        lblEmail.setBounds(50, 50, 100, 25);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(150, 50, 180, 25);
        add(txtEmail);

        lblPassword = new JLabel("Password");
        lblPassword.setBounds(50, 100, 100, 25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(150, 100, 180, 25);
        add(txtPassword);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(70, 170, 100, 35);
        add(btnLogin);

        btnRegister = new JButton("Register");
        btnRegister.setBounds(200, 170, 100, 35);
        add(btnRegister);


        // Login Button
        btnLogin.addActionListener(e -> {

            String email = txtEmail.getText().trim();
            String password = String.valueOf(txtPassword.getPassword()).trim();

            UserDAO dao = new UserDAO();

            boolean result = dao.loginUser(email, password);

            if(result) {

                JOptionPane.showMessageDialog(
                    null,
                    "Login Successful"
                );

                dispose();
                new Dashboard();

            } else {

                JOptionPane.showMessageDialog(
                    null,
                    "Invalid Login"
                );
            }

        });


        // Register Button
        btnRegister.addActionListener(e -> {

            dispose();
            new Register();

        });


        setLocationRelativeTo(null);
        setVisible(true);
    }
}