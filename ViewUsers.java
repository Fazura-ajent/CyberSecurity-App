package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.sql.*;

import connection.DBConnection;


public class ViewUsers extends JFrame {


    JTable table;


    public ViewUsers() {


        setTitle("Registered Users");

        setSize(600,400);

        setLayout(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);



        table = new JTable();


        JScrollPane scroll = new JScrollPane(table);

        scroll.setBounds(30,50,520,250);

        add(scroll);



        loadUsers();



        setVisible(true);

    }



    public void loadUsers() {


        try {


            Connection con = DBConnection.getConnection();


            String sql = "SELECT * FROM users";


            PreparedStatement ps = con.prepareStatement(sql);


            ResultSet rs = ps.executeQuery();



            DefaultTableModel model = new DefaultTableModel();


            model.addColumn("ID");

            model.addColumn("Name");

            model.addColumn("Email");

            model.addColumn("Password");



            while(rs.next()) {


                model.addRow(new Object[]{

                    rs.getInt("id"),

                    rs.getString("name"),

                    rs.getString("email"),

                    rs.getString("password")

                });


            }



            table.setModel(model);



        } catch(Exception e) {


            e.printStackTrace();

        }


    }

}