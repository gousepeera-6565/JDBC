package jdbcpackage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateData {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Connection con = null;
        PreparedStatement pstmt = null;

        String query = "UPDATE students SET stdage = stdage + ? WHERE stdage = ?";

        try {
            // Take input
            System.out.print("Enter increment age value: ");
            int newAge = scan.nextInt();

            System.out.print("Enter old age: ");
            int oldAge = scan.nextInt();

            // Get database connection
            con = DBConnection.getConnection();

            // Prepare statement
            pstmt = con.prepareStatement(query);
            pstmt.setInt(1, newAge);
            pstmt.setInt(2, oldAge);

            // Execute update
            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Age updated successfully.");
            } else {
                System.out.println(" No records updated.");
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
