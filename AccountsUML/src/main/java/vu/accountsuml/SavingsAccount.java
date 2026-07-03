/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vu.accountsuml;

/**
 *
 * @author DELL
 */
public  class SavingsAccount extends Account {
    // Inherits from Account
//public class SavingsAccount extends Account {
    private double interestRate; // e.g., 0.05 for 5%

    public SavingsAccount(String accountNumber, double initialBalance) {
        super(accountNumber, initialBalance);
        this.interestRate = interestRate;
    }

    // Concrete implementation of the abstract transaction method
    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false; // Insufficient funds
    }

    // Concrete implementation of the abstract endOfMonthProcess
    public void endOfMonthProcess() {
        // Add interest to the balance
        balance += (balance * interestRate);
    }

    void addInterest(double d) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

    

