package dao;

import connection.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.User;

public class UserDAO {


    // Register User
    public boolean registerUser(User user) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO users(name,email,password) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());

            int rows = ps.executeUpdate();

            return rows > 0;


        } catch(Exception e) {

            e.printStackTrace();

        }

        return false;
    }



    // Login User
    public boolean loginUser(String email, String password) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE email=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email.trim());

            ResultSet rs = ps.executeQuery();


            if(rs.next()) {

                String dbPassword = rs.getString("password");

                System.out.println("Email found");
                System.out.println("DB Password: " + dbPassword);
                System.out.println("Entered Password: " + password);


                if(dbPassword.trim().equals(password.trim())) {

                    return true;

                }

            } else {

                System.out.println("Email not found");

            }


        } catch(Exception e) {

            e.printStackTrace();

        }


        return false;
    }



    // Get User Details
    public User getUserByEmail(String email) {

        User user = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE email=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email.trim());

            ResultSet rs = ps.executeQuery();


            if(rs.next()) {

                user = new User(
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password")
                );

            }


        } catch(Exception e) {

            e.printStackTrace();

        }


        return user;
    }

}