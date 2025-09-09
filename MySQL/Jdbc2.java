package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Jdbc2 {
	
	    public static void main(String[] args) {
	        // Database connection details
	        String url = "jdbc:mysql://localhost:3306/sys"; // Replace testdb with your DB name
	        String user = "root";  // Replace with your MySQL username
	        String password = "dharshini@1911"; // Replace with your MySQL password

	        try {
	            // Load the JDBC driver
	            Class.forName("com.mysql.cj.jdbc.Driver");

	            // Establish connection
	            Connection con = DriverManager.getConnection(url, user, password);

	            // Create table (if not exists)
	            String createTable = "CREATE TABLE IF NOT EXISTS employee ("
	                    + "empcode INT PRIMARY KEY, "
	                    + "empname VARCHAR(50), "
	                    + "empage INT, "
	                    + "esalary DOUBLE)";
	            con.createStatement().executeUpdate(createTable);

	            // Insert query
	            String sql = "INSERT INTO employee (empcode, empname, empage, esalary) VALUES (?, ?, ?, ?)";
	            PreparedStatement pstmt = con.prepareStatement(sql);

	            // Insert given rows
	            Object[][] data = {
	                    {101, "Jenny", 25, 10000.00},
	                    {102, "Jacky", 30, 20000.00},
	                    {103, "Joe", 20, 40000.00},
	                    {104, "John", 40, 80000.00},
	                    {105, "Shameer", 25, 90000.00}
	            };

	            for (Object[] row : data) {
	                pstmt.setInt(1, (Integer) row[0]);
	                pstmt.setString(2, (String) row[1]);
	                pstmt.setInt(3, (Integer) row[2]);
	                pstmt.setDouble(4, (Double) row[3]);
	                pstmt.executeUpdate();
	            }

	            System.out.println("Data inserted successfully!");

	            // Close connection
	            con.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    
	}

}
