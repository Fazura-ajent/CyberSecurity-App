package gui;

import javax.swing.*;

public class Tips extends JFrame {

    JTextArea textArea;

    public Tips() {

        setTitle("Security Tips");
        setSize(500,400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


        JLabel title = new JLabel("Cyber Security Tips");
        title.setBounds(170,20,200,30);
        add(title);


        textArea = new JTextArea();

        textArea.setText(
            "1. Use Strong Passwords\n\n" +
            "Create passwords with letters, numbers and symbols.\n\n" +

            "2. Enable Two Factor Authentication\n\n" +
            "Add extra security to your accounts.\n\n" +

            "3. Avoid Unknown Links\n\n" +
            "Do not click suspicious links or messages.\n\n" +

            "4. Update Software Regularly\n\n" +
            "Keep applications and operating systems updated.\n\n" +

            "5. Protect Personal Information\n\n" +
            "Do not share sensitive details online."
        );


        textArea.setBounds(50,60,380,250);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setEditable(false);

        add(textArea);


        setVisible(true);
    }
}