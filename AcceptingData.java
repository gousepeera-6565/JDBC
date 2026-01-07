package jdbcpackage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class AcceptingData {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Connection con = null;
        PreparedStatement pstmt = null;

        int id, age;
        String name, phone;

        String query = "INSERT INTO students (stdid, stdname, stdage, stdphone) VALUES (?, ?, ?, ?)";

        try {
            // Taking input from user
            System.out.print("Enter Student ID: ");
            id = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter Student Name: ");
            name = sc.nextLine();

            System.out.print("Enter Student Age: ");
            age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Phone Number: ");
            phone = sc.nextLine();

            // Get database connection
            con = DBConnection.getConnection();

            // Prepare SQL statement
            pstmt = con.prepareStatement(query);
            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setInt(3, age);
            pstmt.setString(4, phone);

            // Execute query
            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Student record inserted successfully.");
            } else {
                System.out.println(" Failed to insert record.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close resources
            try {
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
                sc.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
