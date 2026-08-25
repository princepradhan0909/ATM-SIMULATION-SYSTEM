package atmsimulationSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class Atm {

    private Account account;

    // Collections
    private ArrayList<Transaction> transactions;

    private Scanner sc;

    private AccountDao accountDao;
    private TransactionDao transactionDao;


    // Constructor
    public Atm(Account account) {

        this.account = account;

        transactions = new ArrayList<>();

        sc = new Scanner(System.in);

        accountDao = new AccountDao();

        transactionDao = new TransactionDao();
    }


    // ================= LOGIN =================

    public boolean login() {

        System.out.print("Enter PIN: ");

        String enteredPin = sc.nextLine();

        if (account.getPin().equals(enteredPin)) {

            System.out.println(
                    "\nLogin Successful!");

            return true;

        } else {

            System.out.println(
                    "\nIncorrect PIN!");

            return false;
        }
    }


    // ================= ATM MENU =================

    public void showMenu() {

        while (true) {

            System.out.println(
                    "\n========== ATM MENU ==========");

            System.out.println("1. Balance Inquiry");
            System.out.println("2. Cash Withdrawal");
            System.out.println("3. Cash Deposit");
            System.out.println("4. Change PIN");
            System.out.println("5. Mini Statement");
            System.out.println("6. Exit");

            System.out.print(
                    "Enter your choice: ");

            try {

                int choice =
                        Integer.parseInt(
                                sc.nextLine());

                switch (choice) {

                    case 1:
                        balanceInquiry();
                        break;

                    case 2:
                        withdraw();
                        break;

                    case 3:
                        deposit();
                        break;

                    case 4:
                        changePin();
                        break;

                    case 5:
                        miniStatement();
                        break;

                    case 6:

                        System.out.println(
                                "\nThank you for using ATM.");

                        return;

                    default:

                        System.out.println(
                                "Invalid choice!");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number!");
            }
        }
    }


    // ================= BALANCE =================

    private void balanceInquiry() {

        System.out.println(
                "\nAvailable Balance: Rs. "
                + account.getBalance());
    }


    // ================= WITHDRAW =================

    private void withdraw() {

        System.out.print(
                "\nEnter withdrawal amount: ");

        try {

            double amount =
                    Double.parseDouble(
                            sc.nextLine());

            if (amount <= 0) {

                System.out.println(
                        "Invalid amount!");

                return;
            }

            if (amount > account.getBalance()) {

                System.out.println(
                        "Insufficient Balance!");

                return;
            }


            // Update Account Object
            boolean success =
                    account.withdraw(amount);


            if (success) {

                // Update MySQL
                boolean updated =
                        accountDao.updateBalance(
                                account.getAccountNo(),
                                account.getBalance());


                if (updated) {

                    // Create Transaction Object
                    Transaction transaction =
                            new Transaction(
                                    account.getAccountNo(),
                                    "Withdrawal",
                                    amount);


                    // Store in Collection
                    transactions.add(transaction);


                    // Store in MySQL
                    transactionDao.addTransaction(
                            account.getAccountNo(),
                            "Withdrawal",
                            amount);


                    System.out.println(
                            "\nWithdrawal Successful!");

                    System.out.println(
                            "Please collect your cash.");

                    System.out.println(
                            "Remaining Balance: Rs. "
                            + account.getBalance());

                } else {

                    System.out.println(
                            "Database update failed!");
                }

            }

        } catch (NumberFormatException e) {

            System.out.println(
                    "Please enter a valid amount!");
        }
    }


    // ================= DEPOSIT =================

    private void deposit() {

        System.out.print(
                "\nEnter deposit amount: ");

        try {

            double amount =
                    Double.parseDouble(
                            sc.nextLine());


            if (amount <= 0) {

                System.out.println(
                        "Invalid amount!");

                return;
            }


            // Update Account Object
            account.deposit(amount);


            // Update MySQL
            boolean updated =
                    accountDao.updateBalance(
                            account.getAccountNo(),
                            account.getBalance());


            if (updated) {

                // Create Transaction
                Transaction transaction =
                        new Transaction(
                                account.getAccountNo(),
                                "Deposit",
                                amount);


                // Store in Collection
                transactions.add(transaction);


                // Store in MySQL
                transactionDao.addTransaction(
                        account.getAccountNo(),
                        "Deposit",
                        amount);


                System.out.println(
                        "\nDeposit Successful!");

                System.out.println(
                        "Updated Balance: Rs. "
                        + account.getBalance());

            } else {

                System.out.println(
                        "Database update failed!");
            }

        } catch (NumberFormatException e) {

            System.out.println(
                    "Please enter a valid amount!");
        }
    }


    // ================= CHANGE PIN =================

    private void changePin() {

        System.out.print(
                "\nEnter new 4-digit PIN: ");

        String newPin = sc.nextLine();


        if (!newPin.matches("\\d{4}")) {

            System.out.println(
                    "PIN must contain exactly 4 digits!");

            return;
        }


        boolean updated =
                accountDao.updatePin(
                        account.getAccountNo(),
                        newPin);


        if (updated) {

            account.setPin(newPin);

            System.out.println(
                    "PIN changed successfully!");

        } else {

            System.out.println(
                    "PIN change failed!");
        }
    }


    // ================= MINI STATEMENT =================

    private void miniStatement() {

        transactionDao.showTransactions(
                account.getAccountNo());
    }
}