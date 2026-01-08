package jdbcpackage;

import java.io.File;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class ClobDemo {

    public static void main(String[] args) {

        Connection con = null;
        PreparedStatement pstmt = null;
        Scanner scan = new Scanner(System.in);

        try {
            // Text file (CLOB)
            File file = new File("C:/Users/akbar/BLOB&CLOB/DATA.txt");
            FileReader reader = new FileReader(file);

            // Get connection
            con = DBConnection.getConnection();

            String query = "UPDATE staff SET about = ? WHERE staff_id = ?";
            pstmt = con.prepareStatement(query);

            System.out.print("Enter staff ID: ");
            int id = scan.nextInt();

            pstmt.setCharacterStream(1, reader, (int) file.length());
            pstmt.setInt(2, id);

            int rows = pstmt.executeUpdate();
            System.out.println(rows == 1 ? "Text data updated successfully" : " Update failed");

            reader.close();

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
