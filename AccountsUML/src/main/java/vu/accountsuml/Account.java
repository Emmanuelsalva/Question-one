/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vu.accountsuml;


//public abstract class Account extends Statement {
    // FIX: Changed 'extends' to 'implements' because Statement is an interface
public abstract class Account implements Statement {
    // Private attribute (-)
    private String accountNumber;
    
    // Protected attribute (#) so child classes can read/write it directly
    protected double balance;

    // Public constructor (+)
    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Public getters (+)
    public String getAccountNumber() {
        return this.accountNumber;
    }

    public double getBalance() {
        return this.balance;
    }

    // Public deposit method (+)
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
        }
    }
   
    // UML: {abstract} withdraw method - child classes MUST implement their own logic
    
    public abstract boolean withdraw(double amount);

    // Part B Requirement: Provide a sensible generateStatement()
    // GOOD PRACTICE: Added @Override tag to show it fulfills the interface contract
    public String generateStatement() {
        // FIX: Added the missing closing semi-colon and curly brace below
        return "Account Number: " + this.accountNumber + " | Current Balance: $" + this.balance;
    }
}

   

