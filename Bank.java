// File: Bank.java
import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String bankName;
    private List<Account> accounts;
    
    public Bank(String bankName) {
        this.bankName = bankName;
        this.accounts = new ArrayList<>();
    }
    
    public Account createAccount(String accountNumber, String accountHolder, double initialDeposit) {
        Account newAccount = new Account(accountNumber, accountHolder, initialDeposit);
        accounts.add(newAccount);
        System.out.println("Account created successfully for " + accountHolder);
        return newAccount;
    }
    
    public Account findAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }
    
    public void displayAllAccounts() {
        System.out.println("\n=== " + bankName + " - All Accounts ===");
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
        } else {
            for (Account account : accounts) {
                account.displayAccountInfo();
            }
        }
    }
    
    public String getBankName() {
        return bankName;
    }
    
    public int getTotalAccounts() {
        return accounts.size();
    }
}