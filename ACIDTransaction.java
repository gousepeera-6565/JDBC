package jdbcpackage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class ACIDTransaction {

    static Connection con = null;
    static PreparedStatement senderStmt = null;
    static PreparedStatement receiverStmt = null;

    // Demo PIN (do NOT hardcode in real apps)
    static final int PIN = 6565;

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        try {
            // Get connection
            con = DBConnection.getConnection();

            // Disable auto-commit (start transaction)
            con.setAutoCommit(false);

            String senderQuery =
                    "UPDATE bank SET balance = balance - ? WHERE uid = ?";
            String receiverQuery =
                    "UPDATE bank SET balance = balance + ? WHERE uid = ?";

            senderStmt = con.prepareStatement(senderQuery);
            receiverStmt = con.prepareStatement(receiverQuery);

            // Sender details
            System.out.print("Enter sender UID: ");
            int senderUid = scan.nextInt();

            System.out.print("Enter amount to send: ");
            int amount = scan.nextInt();

            senderStmt.setInt(1, amount);
            senderStmt.setInt(2, senderUid);

            int senderResult = senderStmt.executeUpdate();
            System.out.println("Sender update result: " + senderResult);

            // Receiver details
            System.out.print("Enter receiver UID: ");
            int receiverUid = scan.nextInt();

            receiverStmt.setInt(1, amount);
            receiverStmt.setInt(2, receiverUid);

            int receiverResult = receiverStmt.executeUpdate();
            System.out.println("Receiver update result: " + receiverResult);

            // PIN verification
            System.out.print("Enter PIN: ");
            int enteredPin = scan.nextInt();

            // Commit or rollback
            if (enteredPin == PIN && senderResult == 1 && receiverResult == 1) {
                con.commit();
                System.out.println(" Transaction completed successfully.");
            } else {
                con.rollback();
                System.out.println(" Transaction failed. Rolled back.");
            }

        } catch (Exception e) {
            try {
                if (con != null) con.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                if (senderStmt != null) senderStmt.close();
                if (receiverStmt != null) receiverStmt.close();
                if (con != null) con.close();
                scan.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
