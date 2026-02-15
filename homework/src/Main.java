import java.util.*;

// -------- Interface --------
interface Authenticatable {
    boolean login(String accNo, String pin);
}

// -------- Abstract Account --------
abstract class Account {
    protected String accNo;
    protected String pin;
    protected double balance;

    public Account(String accNo, String pin, double balance) {
        this.accNo = accNo;
        this.pin = pin;
        this.balance = balance;
    }

    public boolean checkPin(String inputPin) {
        return pin.equals(inputPin);
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposit successful. New Balance: " + balance);
    }

    public abstract void withdraw(double amount) throws Exception;
}

// -------- Savings Account --------
class SavingsAccount extends Account {

    public SavingsAccount(String accNo, String pin, double balance) {
        super(accNo, pin, balance);
    }

    @Override
    public void withdraw(double amount) throws Exception {
        if (amount > balance)
            throw new Exception("Insufficient Balance!");
        balance -= amount;
        System.out.println("Withdraw successful. New Balance: " + balance);
    }
}

// -------- Bank Class --------
class Bank {
    private List<Account> accounts = new ArrayList<>();

    public Bank() {
        accounts.add(new SavingsAccount("1001", "1234", 5000));
        accounts.add(new SavingsAccount("1002", "4321", 3000));
    }

    public Account findAccount(String accNo) {
        for (Account a : accounts)
            if (a.accNo.equals(accNo))
                return a;
        return null;
    }
}

// -------- ATM Class --------
class ATM implements Authenticatable {
    private Bank bank = new Bank();
    private Account currentUser = null;
    private Scanner sc = new Scanner(System.in);

    @Override
    public boolean login(String accNo, String pin) {
        Account acc = bank.findAccount(accNo);
        if (acc != null && acc.checkPin(pin)) {
            currentUser = acc;
            return true;
        }
        return false;
    }

    public void start() {
        System.out.println("==== Welcome to ATM ====");

        System.out.print("Enter Account No: ");
        String acc = sc.nextLine();
        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        if (login(acc, pin)) {
            System.out.println("Login Successful!");
            menu();
        } else {
            System.out.println("Invalid Account or PIN");
        }
    }

    private void menu() {
        int choice;
        do {
            System.out.println("\n1.Check Balance\n2.Deposit\n3.Withdraw\n4.Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.println("Balance: " + currentUser.getBalance());
                        break;

                    case 2:
                        System.out.print("Enter amount: ");
                        double d = sc.nextDouble();
                        if (d <= 0) throw new Exception("Invalid Amount!");
                        currentUser.deposit(d);
                        break;

                    case 3:
                        System.out.print("Enter amount: ");
                        double w = sc.nextDouble();
                        if (w <= 0) throw new Exception("Invalid Amount!");
                        currentUser.withdraw(w);
                        break;

                    case 4:
                        System.out.println("Thank you for using ATM");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 4);
    }
}

// -------- Main --------
public class Main {
    public static void main(String[] args) {
        ATM atm = new ATM();
        atm.start();
    }
}
