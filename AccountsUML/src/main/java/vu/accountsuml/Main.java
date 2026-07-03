/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vu.accountsuml;

/**
 *
 * @author DELL
 */
public class Main {
  
 
    public static void main(String[] args) {
        // Create our customer
        Customer customer = new Customer("Jane Green", "CUST-4412");

        // Create a Savings Account ($500 balance)
        SavingsAccount savings = new SavingsAccount("SAV-111", 500.0);
        
        // Create a Current Account ($200 balance, $300 overdraft limit)
        CurrentAccount current = new CurrentAccount("CUR-222", 200.0, 300.0);

        // Add accounts to establish Aggregation
        customer.addAccount(savings);
        customer.addAccount(current);

        System.out.println("=== INITIAL STATEMENTS ===");
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());

        System.out.println("\n=== TESTING WITHDRAWAL RULES ===");
        // Test Savings: Try to withdraw $600 from $500 balance (Should fail)
        boolean checkSavings = savings.withdraw(600.0);
        System.out.println("Savings withdraw $600 success? " + checkSavings + " (Balance: $" + savings.getBalance() + ")");

        // Test Current: Withdraw $400 from $200 balance (Should pass, balance becomes -200)
        boolean checkCurrent = current.withdraw(400.0);
        System.out.println("Current withdraw $400 success? " + checkCurrent + " (Balance: $" + current.getBalance() + ")");

        System.out.println("\n=== TESTING INTEREST ADDITION ===");
        // Add 5% interest to savings ($500 * 0.05 = $25 interest added)
        savings.addInterest(5.0);
        System.out.println("Savings balance after 5% interest: $" + savings.getBalance());

        System.out.println("\n=== TESTING TOTAL WORTH ===");
        // Savings ($525) + Current (-$200) = Total Worth should be $325
        System.out.println("Customer Total Worth: $" + customer.totalWorth());
    }
}


    

