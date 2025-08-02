package Wipro_02AUG;
//WE need to import a package
//load and register the driver
//establish the connection
//create the statements
//execute the query
//process result
//close the connection



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        // Database connection details
        String url = "jdbc:mysql://localhost:3306/jdbc";       // ✅ Use jdbc database
        String userName = "root";
        String pwd = "Rakesh@752001";

        // SQL query
        String query = "SELECT * FROM sample";

        // Load JDBC driver
        Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("Driver loaded successfully!");

        // Connect to database
        Connection con = DriverManager.getConnection(url, userName, pwd);
        System.out.println("Connection created successfully!");

        // Create statement and execute query
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        // Display data
        System.out.println("Data from table:");
        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            String email = rs.getString("email");

            System.out.println("ID: " + id + ", Name: " + name + ", Email: " + email);
        }

        // Close resources
        rs.close();
        st.close();
        con.close();
    }
}
