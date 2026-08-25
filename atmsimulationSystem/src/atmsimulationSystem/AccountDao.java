package atmsimulationSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountDao {

    // Login ke liye account find karega
    public Account login(String accountNo, String pin) {

        String sql =
                "SELECT * FROM accounts " +
                "WHERE account_no = ? AND pin = ?";

        try (
            Connection con =
                    DatabaseConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql)
        ) {

            ps.setString(1, accountNo);
            ps.setString(2, pin);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Account(
                        rs.getString("account_no"),
                        rs.getString("name"),
                        rs.getString("pin"),
                        rs.getDouble("balance")
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Login Error: " + e.getMessage());
        }

        return null;
    }


    // Balance database mein update karega
    public boolean updateBalance(
            String accountNo,
            double balance) {

        String sql =
                "UPDATE accounts " +
                "SET balance = ? " +
                "WHERE account_no = ?";

        try (
            Connection con =
                    DatabaseConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql)
        ) {

            ps.setDouble(1, balance);
            ps.setString(2, accountNo);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println(
                    "Balance Update Error: "
                    + e.getMessage());

            return false;
        }
    }


    // PIN database mein update karega
    public boolean updatePin(
            String accountNo,
            String newPin) {

        String sql =
                "UPDATE accounts " +
                "SET pin = ? " +
                "WHERE account_no = ?";

        try (
            Connection con =
                    DatabaseConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql)
        ) {

            ps.setString(1, newPin);
            ps.setString(2, accountNo);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            System.out.println(
                    "PIN Update Error: "
                    + e.getMessage());

            return false;
        }
    }
}