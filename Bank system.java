import java.util.Scanner;

// Base class Account
class Account {
    String accountNumber;
    double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void displayInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    final void bankPolicy() {
        System.out.println("Bank Policy: All accounts must adhere to the bank's rules and regulations.");
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void deposit(double amount, String currency) {
        balance += amount;
        System.out.println("Deposited " + amount + " " + currency);
    }

    boolean hasSufficientBalance(double withdrawAmount) {
        return balance >= withdrawAmount;
    }
}

// SavingsAccount class
class SavingsAccount extends Account {
    double interestRate;

    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Account Type: Savings Account");
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

// PremiumSavingsAccount class
class PremiumSavingsAccount extends SavingsAccount {
    double premiumBonus;

    public PremiumSavingsAccount(String accountNumber, double balance, double interestRate, double premiumBonus) {
        super(accountNumber, balance, interestRate);
        this.premiumBonus = premiumBonus;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Premium Bonus: " + premiumBonus);
    }
}

// CurrentAccount class
class CurrentAccount extends Account {
    double overdraftLimit;

    public CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Account Type: Current Account");
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }

    @Override
    boolean hasSufficientBalance(double withdrawAmount) {
        return balance + overdraftLimit >= withdrawAmount;
    }
}

// LoanAccount class
class LoanAccount extends Account {
    double loanAmount;

    public LoanAccount(String accountNumber, double balance, double loanAmount) {
        super(accountNumber, balance);
        this.loanAmount = loanAmount;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Account Type: Loan Account");
        System.out.println("Loan Amount: " + loanAmount);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        SavingsAccount savingsAccount = new SavingsAccount("SAV123", 10000, 5);
        savingsAccount.bankPolicy();
        savingsAccount.displayInfo();
        savingsAccount.deposit(5000);
        savingsAccount.deposit(2000, "USD");
        System.out.println("Has sufficient balance: " + savingsAccount.hasSufficientBalance(15000));

        PremiumSavingsAccount premiumSavingsAccount = new PremiumSavingsAccount("PSAV123", 20000, 6, 1000);
        premiumSavingsAccount.bankPolicy();
        premiumSavingsAccount.displayInfo();

        CurrentAccount currentAccount = new CurrentAccount("CUR123", 5000, 2000);
        currentAccount.bankPolicy();
        currentAccount.displayInfo();
        System.out.println("Has sufficient balance: " + currentAccount.hasSufficientBalance(6000));

        LoanAccount loanAccount = new LoanAccount("LN123", 0, 100000);
        loanAccount.bankPolicy();
        loanAccount.displayInfo();
    }
}