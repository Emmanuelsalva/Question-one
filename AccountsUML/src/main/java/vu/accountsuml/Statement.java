/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vu.accountsuml;

/**
 *
 * @author DELL
 */
public class Statement {
    // Public interface for transactions
public interface Transaction {
    // Interfaces only contain public abstract methods by default
    void deposit(double amount);
    boolean withdraw(double amount);
}

    
}
