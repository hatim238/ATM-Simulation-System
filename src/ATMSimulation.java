import java.util.Scanner;

abstract class ATM {
    protected double balance;

    ATM(double balance) {
        this.balance = balance;
    }

    abstract void withdraw(double amount);
    abstract void deposit(double amount);
    abstract void checkBalance();
}

class NepalBankATM extends ATM {

    NepalBankATM(double balance) {
        super(balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdraw Successful: Rs " + amount);
        } else {
            System.out.println("Invalid or Insufficient Balance!");
        }
    }

    @Override
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit Successful: Rs " + amount);
        } else {
            System.out.println("Invalid Deposit Amount!");
        }
    }

    @Override
    void checkBalance() {
        System.out.println("Current Balance: Rs " + balance);
    }
}

public class ATMSimulation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ATM atm = new NepalBankATM(10000);

        int correctPin = 1234;
        int attempts = 0;
        boolean accessGranted = false;

        /* ---------- PIN VERIFICATION ---------- */
        while (attempts < 3) {
            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();

            if (pin == correctPin) {
                accessGranted = true;
                break;
            } else {
                attempts++;
                System.out.println("Wrong PIN! Attempts left: " + (3 - attempts));
            }
        }

        if (!accessGranted) {
            System.out.println("Account Blocked! Too many wrong attempts.");
            sc.close();
            return;
        }

        /* ---------- ATM MENU ---------- */
        int choice;
        double amount;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("Press 1 : Withdraw");
            System.out.println("Press 2 : Deposit");
            System.out.println("Press 3 : Check Balance");
            System.out.println("Press 4 : Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to withdraw: ");
                    amount = sc.nextDouble();
                    atm.withdraw(amount);
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    amount = sc.nextDouble();
                    atm.deposit(amount);
                    break;

                case 3:
                    atm.checkBalance();
                    break;

                case 4:
                    System.out.println("Thank you for using ATM!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}