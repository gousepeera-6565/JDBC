package jdbcpackage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReadData {

    public static void main(String[] args) {

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        String query = "SELECT stdid, stdname, stdage, stdphone FROM students";

        try {
            // Get connection
            con = DBConnection.getConnection();

            // Prepare statement
            pstmt = con.prepareStatement(query);

            // Execute query
            rs = pstmt.executeQuery();

            // Display header
            System.out.println("ID   Name       Age  Phone");
            System.out.println("--------------------------------");

            // Process result set
            while (rs.next()) {
                int id = rs.getInt("stdid");
                String name = rs.getString("stdname");
                int age = rs.getInt("stdage");
                String phone = rs.getString("stdphone");

                System.out.printf("%-4d %-10s %-4d %s%n", id, name, age, phone);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close resources
            DBConnection.closeResources(rs, pstmt, con);
        }
    }
}
