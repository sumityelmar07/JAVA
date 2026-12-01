import java.util.Scanner;

 class BankAccount {
     private int accountNumber;
     private String accountHolderName;
     private double balance;

     // Constructor
     BankAccount(int accountNumber, String accountHolderName, double balance) {
         this.accountNumber = accountNumber;
         this.accountHolderName = accountHolderName;
         this.balance = balance;
     }

     // Deposit method
     void deposit(double amount) {
         if (amount > 0) {
             balance = balance + amount;
             System.out.println("Amount deposited successfully.");
         } else {
             System.out.println("Invalid deposit amount.");
         }
     }

     // Withdraw method
     void withdraw(double amount) {
         if (amount > 0 && amount <= balance) {
             balance = balance - amount;
             System.out.println("Amount withdrawn successfully.");
         } else {
             System.out.println("Invalid withdrawal amount.");




         }
     }

     // Display method
     void displayDetails() {
         System.out.println("\nAccount Number: " + accountNumber);
         System.out.println("Account Holder Name: " + accountHolderName);
         System.out.println("Balance: " + balance);
     }
 }

 public class ASS_2_BankAccountDemo {
     public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);

         System.out.print("Enter Account Number: ");
         int accountNumber = sc.nextInt();
         sc.nextLine();

         System.out.print("Enter Account Holder Name: ");
         String accountHolderName = sc.nextLine();

         System.out.print("Enter Initial Balance: ");
         double balance = sc.nextDouble();

         BankAccount account =
                 new BankAccount(accountNumber, accountHolderName, balance);

         account.displayDetails();

         System.out.print("\nEnter amount to deposit: ");
         double depositAmount = sc.nextDouble();
         account.deposit(depositAmount);

         account.displayDetails();

         System.out.print("\nEnter amount to withdraw: ");
         double withdrawAmount = sc.nextDouble();
         account.withdraw(withdrawAmount);

         account.displayDetails();

         sc.close();
     }
 }
