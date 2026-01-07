package jdbcpackage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

public class MetaDataDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/gouse";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "your_password"; // change before run

    static Connection con = null;
    static Statement stmt = null;
    static ResultSet rs = null;
    static ResultSetMetaData rsmd = null;

    private static final String QUERY = "SELECT * FROM fees";

    public static void main(String[] args) {

        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create connection
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);

            // Create statement
            stmt = con.createStatement();

            // Execute query
            rs = stmt.executeQuery(QUERY);

            // Get metadata
            rsmd = rs.getMetaData();

            int columnCount = rsmd.getColumnCount();
            System.out.println("Number of columns: " + columnCount);

            // IMPORTANT FIX: i <= columnCount
            for (int i = 1; i <= columnCount; i++) {
                System.out.println(
                        "\nColumn Number: " + i +
                        "\n\tColumn Name: " + rsmd.getColumnName(i) +
                        "\n\tColumn Type: " + rsmd.getColumnTypeName(i) +
                        "\n\tNullable: " + (rsmd.isNullable(i) == ResultSetMetaData.columnNullable ? "Yes" : "No") +
                        "\n\tAuto Increment: " + (rsmd.isAutoIncrement(i) ? "Yes" : "No")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close resources
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
