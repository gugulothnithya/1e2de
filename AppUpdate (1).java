import java.sql.*;

public class AppUpdate {
    public static void main(String[] args) 
    throws ClassNotFoundException, SQLException {
        // Database connection details
        String jdbcUrl = "jdbc:mysql://localhost:3306/shivan"; 
        String username = "root";   
        String password = "Webtech@1234";  

        // Load MySQL JDBC Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Establish connection
        Connection connection = DriverManager.getConnection(jdbcUrl, username, password);

        // SQL query for UPDATE
        String sql = "UPDATE student SET name = ?, address = ? WHERE id = ?";

        // Create PreparedStatement
        PreparedStatement statement = connection.prepareStatement(sql);

        // Set values
        statement.setString(1, "shivan");  // new name
        statement.setString(2, "Bangalore");     // new address
        statement.setString(3, "abcd12");       // condition: which student id to update

        // Execute update
        int rowsUpdated = statement.executeUpdate();
        if (rowsUpdated > 0) {
            System.out.println("Student record updated successfully!");
        } else {
            System.out.println("No record found with the given ID.");
        }

        // Close resources
        statement.close();
        connection.close();
    }
}