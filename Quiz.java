package gui;

import javax.swing.*;
import java.sql.*;

import connection.DBConnection;

public class Quiz extends JFrame {

    JLabel questionLabel;
    JRadioButton option1;
    JRadioButton option2;
    JRadioButton option3;
    JButton submit;

    ButtonGroup group;

    ResultSet rs;

    String correctAnswer;

    int score = 0;


    public Quiz() {

        setTitle("Cyber Security Quiz");
        setSize(500,350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


        questionLabel = new JLabel();
        questionLabel.setBounds(50,40,400,30);
        add(questionLabel);


        option1 = new JRadioButton();
        option1.setBounds(50,90,350,30);
        add(option1);


        option2 = new JRadioButton();
        option2.setBounds(50,130,350,30);
        add(option2);


        option3 = new JRadioButton();
        option3.setBounds(50,170,350,30);
        add(option3);


        group = new ButtonGroup();

        group.add(option1);
        group.add(option2);
        group.add(option3);



        submit = new JButton("Submit");
        submit.setBounds(170,230,120,35);
        add(submit);



        loadQuestions();



        submit.addActionListener(e -> checkAnswer());


        setVisible(true);

    }



    public void loadQuestions(){

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM quiz";

            PreparedStatement ps = con.prepareStatement(sql);

            rs = ps.executeQuery();


            showNextQuestion();


        } catch(Exception e){

            e.printStackTrace();

        }

    }



    public void showNextQuestion(){

        try {

            if(rs.next()){

                questionLabel.setText(rs.getString("question"));

                option1.setText(rs.getString("option1"));

                option2.setText(rs.getString("option2"));

                option3.setText(rs.getString("option3"));

                correctAnswer = rs.getString("answer");


                group.clearSelection();

            }
            else{

                JOptionPane.showMessageDialog(
                null,
                "Quiz Completed\nYour Score: " + score
                );

                dispose();

            }


        } catch(Exception e){

            e.printStackTrace();

        }

    }



    public void checkAnswer(){

        if(
        (option1.isSelected() && option1.getText().equals(correctAnswer)) ||
        (option2.isSelected() && option2.getText().equals(correctAnswer)) ||
        (option3.isSelected() && option3.getText().equals(correctAnswer))
        ){

            score++;

        }


        showNextQuestion();

    }

}