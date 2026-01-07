package jdbcpackage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteData {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Connection con = null;
        PreparedStatement pstmt = null;

        System.out.print("Enter Student ID to delete: ");
        int id = scan.nextInt();

        String query = "DELETE FROM students WHERE stdid = ?";

        try {
            // Get database connection
            con = DBConnection.getConnection();

            // Prepare statement
            pstmt = con.prepareStatement(query);
            pstmt.setInt(1, id);

            // Execute delete
            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Student record deleted successfully.");
            } else {
                System.out.println("Student ID not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
                scan.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
