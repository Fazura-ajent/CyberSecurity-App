package gui;

import javax.swing.*;

public class Threats extends JFrame {

    JTextArea textArea;

    public Threats() {

        setTitle("Cyber Threats");
        setSize(500,400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


        JLabel title = new JLabel("Common Cyber Threats");
        title.setBounds(170,20,200,30);
        add(title);


        textArea = new JTextArea();

        textArea.setText(
            "1. Malware\n\n" +
            "Malware is harmful software that can damage systems or steal information.\n\n" +

            "2. Phishing\n\n" +
            "Phishing uses fake emails or websites to trick users and steal data.\n\n" +

            "3. Ransomware\n\n" +
            "Ransomware blocks access to files and demands payment.\n\n" +

            "4. Virus\n\n" +
            "A virus is a program that can infect files and affect system performance.\n\n" +

            "5. Social Engineering\n\n" +
            "Attackers manipulate people to reveal confidential information."
        );


        textArea.setBounds(50,60,380,250);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setEditable(false);

        add(textArea);


        setVisible(true);
    }
}