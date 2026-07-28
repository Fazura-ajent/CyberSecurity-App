package gui;

import javax.swing.*;

public class OnlineSafety extends JFrame {

    JTextArea textArea;

    public OnlineSafety() {

        setTitle("Online Safety");
        setSize(500,400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


        JLabel title = new JLabel("Online Safety Tips");
        title.setBounds(170,20,200,30);
        add(title);


        textArea = new JTextArea();

        textArea.setText(
            "Online Safety Rules\n\n" +
            "1. Do not share personal information online.\n\n" +
            "2. Avoid clicking unknown links.\n\n" +
            "3. Use secure websites (HTTPS).\n\n" +
            "4. Be careful while using public Wi-Fi.\n\n" +
            "5. Keep your apps and software updated.\n\n" +
            "6. Report suspicious activities."
        );


        textArea.setBounds(50,60,380,250);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setEditable(false);

        add(textArea);


        setVisible(true);
    }
}