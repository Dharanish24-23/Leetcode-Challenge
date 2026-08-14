package day3;


//Custom Exception
class InvalidTransactionException extends Exception {
 public InvalidTransactionException(String message) {
     super(message);
 }
}

//Abstract Parent Class
abstract class BankAccount {

 // Encapsulation
 private String accountNumber;
 private String accountHolderName;
 private double balance;

 // Constructor
 public BankAccount(String accountNumber, String accountHolderName,
                    double balance) throws InvalidTransactionException {

     if (balance < 0) {
         throw new InvalidTransactionException(
                 "Initial balance cannot be negative."
         );
     }

     this.accountNumber = accountNumber;
     this.accountHolderName = accountHolderName;
     this.balance = balance;
 }

 // Getters
 public String getAccountNumber() {
     return accountNumber;
 }

 public String getAccountHolderName() {
     return accountHolderName;
 }

 public double getBalance() {
     return balance;
 }

 // Deposit method
 public void deposit(double amount)
         throws InvalidTransactionException {

     if (amount <= 0) {
         throw new InvalidTransactionException(
                 "Deposit amount must be greater than zero."
         );
     }

     balance += amount;

     System.out.println("Deposit successful: Rs." + amount);
 }

 // Protected method to update balance
 protected void reduceBalance(double amount) {
     balance -= amount;
 }

 // Abstract method
 public abstract void withdraw(double amount)
         throws InvalidTransactionException;
}

//Savings Account
class SavingsAccount extends BankAccount {

 public SavingsAccount(String accountNumber, String accountHolderName,
                       double balance)
         throws InvalidTransactionException {

     super(accountNumber, accountHolderName, balance);
 }

 @Override
 public void withdraw(double amount)
         throws InvalidTransactionException {

     if (amount <= 0) {
         throw new InvalidTransactionException(
                 "Withdrawal amount must be greater than zero."
         );
     }

     if (amount > getBalance()) {
         throw new InvalidTransactionException(
                 "Insufficient balance in Savings Account."
         );
     }

     reduceBalance(amount);

     System.out.println("Savings withdrawal successful: Rs." + amount);
 }
}

//Current Account
class CurrentAccount extends BankAccount {

 private static final double MINIMUM_BALANCE = 1000;

 public CurrentAccount(String accountNumber, String accountHolderName,
                       double balance)
         throws InvalidTransactionException {

     super(accountNumber, accountHolderName, balance);
 }

 @Override
 public void withdraw(double amount)
         throws InvalidTransactionException {

     if (amount <= 0) {
         throw new InvalidTransactionException(
                 "Withdrawal amount must be greater than zero."
         );
     }

     if (getBalance() - amount < MINIMUM_BALANCE) {
         throw new InvalidTransactionException(
                 "Withdrawal denied. Minimum balance of Rs."
                         + MINIMUM_BALANCE + " must be maintained."
         );
     }

     reduceBalance(amount);

     System.out.println("Current withdrawal successful: Rs." + amount);
 }
}

//Main Class
public class BankingSystem {

 public static void main(String[] args) {

     try {

         // Parent reference -> Child object
         BankAccount savingsAccount =
                 new SavingsAccount(
                         "SA1001",
                         "Dharanish",
                         10000
                 );

         BankAccount currentAccount =
                 new CurrentAccount(
                         "CA2001",
                         "Arun",
                         15000
                 );

         System.out.println("===== SAVINGS ACCOUNT =====");

         System.out.println("Account Number: "
                 + savingsAccount.getAccountNumber());

         System.out.println("Account Holder: "
                 + savingsAccount.getAccountHolderName());

         savingsAccount.deposit(2000);

         savingsAccount.withdraw(3000);

         System.out.println("Final Balance: Rs."
                 + savingsAccount.getBalance());

         // Invalid transaction
         try {
             savingsAccount.withdraw(50000);
         } catch (InvalidTransactionException e) {
             System.out.println("Error: " + e.getMessage());
         }

         System.out.println("\n===== CURRENT ACCOUNT =====");

         System.out.println("Account Number: "
                 + currentAccount.getAccountNumber());

         System.out.println("Account Holder: "
                 + currentAccount.getAccountHolderName());

         currentAccount.deposit(3000);

         currentAccount.withdraw(5000);

         System.out.println("Final Balance: Rs."
                 + currentAccount.getBalance());

         // Invalid transaction
         try {
             currentAccount.withdraw(12000);
         } catch (InvalidTransactionException e) {
             System.out.println("Error: " + e.getMessage());
         }

     } catch (InvalidTransactionException e) {

         System.out.println("Account Error: " + e.getMessage());

     } finally {

         System.out.println("\nBank transaction completed.");
     }
 }
}