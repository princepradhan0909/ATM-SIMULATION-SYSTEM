package atmsimulationSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TransactionDao {

    // Transaction database mein save karega
    public void addTransaction(
            String accountNo,
            String type,
            double amount) {

        String sql =
                "INSERT INTO transactions " +
                "(account_no, type, amount) " +
                "VALUES (?, ?, ?)";

        try (
            Connection con =
                    DatabaseConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql)
        ) {

            ps.setString(1, accountNo);
            ps.setString(2, type);
            ps.setDouble(3, amount);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(
                    "Transaction Error: "
                    + e.getMessage());
        }
    }


    // Mini Statement
    public void showTransactions(
            String accountNo) {

        String sql =
                "SELECT type, amount, transaction_date " +
                "FROM transactions " +
                "WHERE account_no = ? " +
                "ORDER BY transaction_date DESC";

        try (
            Connection con =
                    DatabaseConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql)
        ) {

            ps.setString(1, accountNo);

            ResultSet rs =
                    ps.executeQuery();

            System.out.println(
                    "\n======= MINI STATEMENT =======");

            while (rs.next()) {

                System.out.println(
                        rs.getString("type")
                        + " | Rs. "
                        + rs.getDouble("amount")
                        + " | "
                        + rs.getTimestamp(
                                "transaction_date"));
            }

        } catch (Exception e) {

            System.out.println(
                    "Statement Error: "
                    + e.getMessage());
        }
    }
}