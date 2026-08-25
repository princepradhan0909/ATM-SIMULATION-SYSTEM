package atmsimulationSystem;

public class Account {

    // Private variables = Encapsulation
    private String accountNo;
    private String name;
    private String pin;
    private double balance;

    // Constructor
    public Account(String accountNo, String name,
                   String pin, double balance) {

        this.accountNo = accountNo;
        this.name = name;
        this.pin = pin;
        this.balance = balance;
    }

    // Getters
    public String getAccountNo() {
        return accountNo;
    }

    public String getName() {
        return name;
    }

    public String getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    // PIN change
    public void setPin(String pin) {
        this.pin = pin;
    }

    // Deposit
    public void deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;
        }
    }

    // Withdrawal
    public boolean withdraw(double amount) {

        if (amount > 0 && amount <= balance) {

            balance = balance - amount;
            return true;
        }

        return false;
    }
}