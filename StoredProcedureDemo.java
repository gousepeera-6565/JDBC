package jdbcpackage;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Types;
import java.util.Scanner;

public class StoredProcedureDemo {

    private static Connection con = null;
    private static CallableStatement callStmt = null;

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        try {
            // Get database connection
            con = DBConnection.getConnection();

            // Prepare callable statement
            callStmt = con.prepareCall("{ call emp_count(?, ?) }");

            System.out.print("Enter the department name: ");
            String dept = scan.nextLine();

            // IN parameter
            callStmt.setString(1, dept);

            // OUT parameter
            callStmt.registerOutParameter(2, Types.INTEGER);

            // Execute stored procedure
            callStmt.execute();

            // Get output
            int count = callStmt.getInt(2);
            System.out.println("Number of employees in " + dept + " department: " + count);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (callStmt != null) callStmt.close();
                if (con != null) con.close();
                scan.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
