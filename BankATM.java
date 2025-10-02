import java.util.*;

class User {
    String holderName;
    String accountNumber;
    String pin;
    double balance;
    LinkedList<String> transactions = new LinkedList<>();
    

    User(String holderName, String accountNumber, String pin) {
        this.holderName = holderName;
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = 0;
    }

    void deposit(double amount) {
        balance += amount;
        String record = "Deposited Rs." + amount;
        transactions.add(record);
        undoStack.push(record);
    }

    boolean withdraw(double amount) {
        if (balance -amount >= 1000) {
            balance -= amount;
            String record = "Withdrew Rs." + amount;
            transactions.add(record);
            
            return true;
        } else {
            return false;
        }
    }

    void showHistory() {
        System.out.println("Transaction History:");
        for (String t : transactions) {
            System.out.println(" - " + t);
        }
    }
}

public class BankATM {
    static HashMap<String, User> accounts = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n Welcome to Bank");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> login();
                case 3 -> {
                    System.out.println("Thank you for banking with us!");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    static void createAccount() {
        System.out.print("Enter Account Holder Name: ");
        String holderName = sc.nextLine();
        System.out.print("Enter Account Number: ");
        String accountNumber = sc.nextLine();
        System.out.print("Set 4 digit PIN: ");
        String pin = sc.nextLine();
        accounts.put(accountNumber, new User(holderName,accountNumber, pin));
        System.out.println("Account created successfully.");
    }

    static void login() {
        System.out.print("Enter Account Holder Name: ");
        String holderName = sc.nextLine();
        System.out.print("Enter Account Number: ");
        String accountNumber = sc.nextLine();
        System.out.print("PIN: ");
        String pin = sc.nextLine();

        User user = accounts.get(accountNumber);
        if (user != null && user.pin.equals(pin)) {
            System.out.println("Login successful");
            userMenu(user);
        } else {
            System.out.println("Invalid credentials");
        }
    }

    static void userMenu(User user) {
        while (true) {
            System.out.println("\nChoose an operation:");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View History");
            System.out.println("5. Logout");

            int ch = sc.nextInt();
            switch (ch) {
                case 1 -> System.out.println("Balance: Rs." + user.balance);
                case 2 -> {
                    System.out.print("Amount to deposit: Rs.");
                    double amt = sc.nextDouble();
                    user.deposit(amt);
                    System.out.println("Deposited Rs." + amt);
                }
                case 3 -> {
                    System.out.print("Amount to withdraw: Rs.");
                    double amt = sc.nextDouble();
                    if (user.withdraw(amt))
                        System.out.println("Withdrew Rs." + amt);
                    else
                        System.out.println("Insufficient balance");
                }
                case 4 -> user.showHistory();
                case 6 -> {
                    System.out.println("Logged out");
                    return;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }
}
