package jdbcpackage;

import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class BlobDemo {

    public static void main(String[] args) {

        Connection con = null;
        PreparedStatement pstmt = null;
        Scanner scan = new Scanner(System.in);

        try {
            // Image file (BLOB)
            File file = new File("C:/Users/akbar/BLOB&CLOB/IMG/MS_Dhoni.jpg");
            FileInputStream fis = new FileInputStream(file);

            // Get connection
            con = DBConnection.getConnection();

            String query = "UPDATE staff SET profilepic = ? WHERE staff_id = ?";
            pstmt = con.prepareStatement(query);

            System.out.print("Enter staff ID: ");
            int id = scan.nextInt();

            pstmt.setBinaryStream(1, fis, (int) file.length());
            pstmt.setInt(2, id);

            int rows = pstmt.executeUpdate();
            System.out.println(rows == 1 ? " Image uploaded successfully" : " Upload failed");

            fis.close();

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
