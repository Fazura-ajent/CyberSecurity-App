package gui;

import javax.swing.*;

public class Dashboard extends JFrame {

    JButton btnThreats;
    JButton btnTips;
    JButton btnPassword;
    JButton btnSafety;
    JButton btnQuiz;
    JButton btnAbout;
    JButton btnLogout;

    public Dashboard() {

        setTitle("Cyber Security Awareness Dashboard");
        setSize(500,500);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("Cyber Security Awareness App");
        title.setBounds(100,20,300,30);
        add(title);

        btnThreats = new JButton("Cyber Threats");
        btnThreats.setBounds(150,70,200,35);
        add(btnThreats);

        btnTips = new JButton("Security Tips");
        btnTips.setBounds(150,120,200,35);
        add(btnTips);

        btnPassword = new JButton("Password Safety");
        btnPassword.setBounds(150,170,200,35);
        add(btnPassword);

        btnSafety = new JButton("Online Safety");
        btnSafety.setBounds(150,220,200,35);
        add(btnSafety);

        btnQuiz = new JButton("Quiz");
        btnQuiz.setBounds(150,270,200,35);
        add(btnQuiz);

        btnAbout = new JButton("About");
        btnAbout.setBounds(150,320,200,35);
        add(btnAbout);

        btnLogout = new JButton("Logout");
        btnLogout.setBounds(150,370,200,35);
        add(btnLogout);

        btnThreats.addActionListener(e -> new Threats());

        btnTips.addActionListener(e -> new Tips());

        btnPassword.addActionListener(e -> new PasswordSafety());

        btnSafety.addActionListener(e -> new OnlineSafety());

        btnQuiz.addActionListener(e -> new Quiz());

        btnAbout.addActionListener(e -> new About());

        btnLogout.addActionListener(e -> {
            dispose();
            new Login();
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}