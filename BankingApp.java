// File: BankingApp.java
import java.util.Scanner;

public class BankingApp {
    private static Bank bank = new Bank("MyBank");
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("Welcome to " + bank.getBankName() + " Banking System!");
        
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    createNewAccount();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    bank.displayAllAccounts();
                    break;
                case 6:
                    running = false;
                    System.out.println("Thank you for using " + bank.getBankName() + "!");
                    break;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n===== Banking Menu =====");
        System.out.println("1. Create New Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Check Balance");
        System.out.println("5. View All Accounts");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }
    
    private static void createNewAccount() {
        System.out.print("\nEnter Account Number: ");
        String accountNumber = scanner.next();
        scanner.nextLine(); // consume newline
        
        System.out.print("Enter Account Holder Name: ");
        String holderName = scanner.nextLine();
        
        System.out.print("Enter Initial Deposit: $");
        double initialDeposit = getDoubleInput();
        
        bank.createAccount(accountNumber, holderName, initialDeposit);
    }
    
    private static void depositMoney() {
        System.out.print("\nEnter Account Number: ");
        String accountNumber = scanner.next();
        
        Account account = bank.findAccount(accountNumber);
        if (account != null) {
            System.out.print("Enter Deposit Amount: $");
            double amount = getDoubleInput();
            account.deposit(amount);
        } else {
            System.out.println("Account not found!");
        }
    }
    
    private static void withdrawMoney() {
        System.out.print("\nEnter Account Number: ");
        String accountNumber = scanner.next();
        
        Account account = bank.findAccount(accountNumber);
        if (account != null) {
            System.out.print("Enter Withdrawal Amount: $");
            double amount = getDoubleInput();
            account.withdraw(amount);
        } else {
            System.out.println("Account not found!");
        }
    }
    
    private static void checkBalance() {
        System.out.print("\nEnter Account Number: ");
        String accountNumber = scanner.next();
        
        Account account = bank.findAccount(accountNumber);
        if (account != null) {
            account.displayAccountInfo();
        } else {
            System.out.println("Account not found!");
        }
    }
    
    private static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Please enter a number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
    
    private static double getDoubleInput() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input! Please enter a valid amount: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}