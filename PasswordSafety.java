package gui;

import javax.swing.*;

public class PasswordSafety extends JFrame {

    JTextArea textArea;

    public PasswordSafety() {

        setTitle("Password Safety");
        setSize(500,400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


        JLabel title = new JLabel("Password Safety Tips");
        title.setBounds(170,20,200,30);
        add(title);


        textArea = new JTextArea();

        textArea.setText(
            "Password Safety Rules\n\n" +
            "1. Use strong passwords\n\n" +
            "2. Use different passwords for different accounts\n\n" +
            "3. Enable Two Factor Authentication\n\n" +
            "4. Never share your password\n\n" +
            "5. Change passwords regularly\n\n" +
            "6. Avoid saving passwords on unknown devices"
        );


        textArea.setBounds(50,60,380,250);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setEditable(false);

        add(textArea);


        setVisible(true);
    }
}