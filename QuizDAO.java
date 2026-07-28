package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import connection.DBConnection;

public class QuizDAO {

    public void getQuestions() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM quiz";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();


            while(rs.next()) {

                System.out.println(
                    "Question: " + rs.getString("question")
                );

                System.out.println(
                    "Option 1: " + rs.getString("option1")
                );

                System.out.println(
                    "Option 2: " + rs.getString("option2")
                );

                System.out.println(
                    "Option 3: " + rs.getString("option3")
                );

                System.out.println(
                    "Answer: " + rs.getString("answer")
                );

                System.out.println("-------------------");

            }


        } catch(Exception e) {

            e.printStackTrace();

        }

    }
}