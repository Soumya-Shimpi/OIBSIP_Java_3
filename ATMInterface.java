import java.util.*;

class ATM {

    private double balance = 2000;
    private double amount;
    private List<String> transactions = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void start() {
        System.out.println("Enter User ID: ");
        int userId = sc.nextInt();

        System.out.println("Enter Account PIN: ");
        int pin = sc.nextInt();

        if (authenticate(userId, pin)) {
            menu();
        } else {
            System.out.println("Invalid User Id and PIN!");
        }
    }

    private boolean authenticate(int userId, int pin) {
        return userId == 1919 && pin == 7074;
    }

    private void menu() {
        int ch;
        do {
            System.out.println("\n------- ATM MENU -------");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Exit");

            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    showHistory();
                    break;
                case 2:
                    withdraw();
                    break;
                case 3:
                    deposit();
                    break;
                case 4:
                    transfer();
                    break;
                case 5:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        } while (ch != 5);
    }

    public void showHistory() {
        if (transactions.isEmpty()) {
            System.out.println("No Transaction History.");
        } else {
            for (String t : transactions) {
                System.out.println(t);
            }
        }
    }

    private void withdraw() {
        System.out.println("Enter Amount to Withdraw: ");
        amount = sc.nextDouble();

        if (amount <= balance) {
            balance -= amount;
            transactions.add("Withdraw: " + amount);
            System.out.println("Withdrawal Successful.");
        } else {
            System.out.println("Insufficient Balance.");
        }
    }

    private void deposit() {
        System.out.println("Enter Amount to Deposit: ");
        amount = sc.nextDouble();

        if (amount > 0) {
            balance += amount;
            transactions.add("Deposited: " + amount);
            System.out.println("Amount Deposited Successfully.");
        } else {
            System.out.println("Invalid Deposit Amount.");
        }
    }

    private void transfer() {
        System.out.println("Enter Recipient Account No.: ");
        int acc = sc.nextInt();

        System.out.println("Enter Amount: ");
        amount = sc.nextDouble();

        if (amount <= balance) {
            balance -= amount;
            transactions.add("Transfer to " + acc + ": " + amount);
            System.out.println("Transferred Successfully.");
        } else {
            System.out.println("Insufficient Balance.");
        }
    }
}

public class ATMInterface {
    public static void main(String[] args) {
        ATM atm = new ATM();
        atm.start();
    }
}
