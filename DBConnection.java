package connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/cyber_security";

    private static final String USER = "root";

    private static final String PASSWORD = "Fazu@6126";

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            System.out.println("Database Connected Successfully");
            System.out.println(con.getCatalog());
        } catch (Exception e) {

            e.printStackTrace();

        }

        return con;
    }
}
