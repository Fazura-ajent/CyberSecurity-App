import gui.AdminLogin;
import gui.Login;
import javax.swing.*;


public class Main {


    public static void main(String[] args) {


        JFrame frame = new JFrame("Cyber Security App");

        frame.setSize(400,300);

        frame.setLayout(null);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



        JLabel title = new JLabel("Cyber Security Awareness App");

        title.setBounds(80,40,250,30);

        frame.add(title);



        JButton userLogin = new JButton("User Login");

        userLogin.setBounds(120,90,150,35);

        frame.add(userLogin);



        JButton adminLogin = new JButton("Admin Login");

        adminLogin.setBounds(120,150,150,35);

        frame.add(adminLogin);



        userLogin.addActionListener(e -> {

            new Login();

        });



        adminLogin.addActionListener(e -> {

            new AdminLogin();

        });



        frame.setVisible(true);

    }

}