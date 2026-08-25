package atmsimulationSystem;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AccountDao accountDao = new AccountDao();

        System.out.println("================================");
        System.out.println("      ATM SIMULATION SYSTEM");
        System.out.println("================================");

        int attempts = 0;
        Account account = null;

        // Maximum 3 login attempts
        while (attempts < 3) {

            System.out.print("\nEnter Account Number: ");
            String accountNo = sc.nextLine();

            System.out.print("Enter PIN: ");
            String pin = sc.nextLine();

            account = accountDao.login(accountNo, pin);

            if (account != null) {

                System.out.println(
                        "\nLogin Successful!");

                System.out.println(
                        "Welcome " + account.getName() + "!");

                break;

            } else {

                attempts++;

                System.out.println(
                        "\nInvalid Account Number or PIN!");

                System.out.println(
                        "Attempts remaining: "
                        + (3 - attempts));
            }
        }

        // 3 attempts complete
        if (account == null) {

            System.out.println(
                    "\nToo many failed attempts.");

            System.out.println(
                    "ATM session terminated.");

            sc.close();
            return;
        }

        // Start ATM
        Atm atm = new Atm(account);

        atm.showMenu();

        sc.close();
    }
}