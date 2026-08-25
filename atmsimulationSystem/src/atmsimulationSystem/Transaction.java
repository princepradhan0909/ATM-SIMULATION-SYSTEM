package atmsimulationSystem;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String accountNo;
    private String type;
    private double amount;
    private LocalDateTime dateTime;

    // Constructor
    public Transaction(String accountNo, String type, double amount) {

        this.accountNo = accountNo;
        this.type = type;
        this.amount = amount;
        this.dateTime = LocalDateTime.now();
    }

    // Getters
    public String getAccountNo() {
        return accountNo;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    // Transaction ko readable format mein dikhane ke liye
    @Override
    public String toString() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        return type
                + " | Rs. " + amount
                + " | " + dateTime.format(formatter);
    }
}