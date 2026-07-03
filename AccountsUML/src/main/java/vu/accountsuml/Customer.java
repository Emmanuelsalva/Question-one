
package vu.accountsuml;

import java.util.ArrayList;
import java.util.List;
public class Customer {
   
    private String name;
    private String customerId;
    
    // Aggregation: Customer has a collection of Accounts
    private List<Account> accounts;

    public Customer(String name, String customerId) {
        this.name = name;
        this.customerId = customerId;
        this.accounts = new ArrayList<>();
    }

    // Method to add an account to the customer (establishing the link)
    public void addAccount(Account account) {
        accounts.add(account);
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public String getName() {
        return name;
    }

    String totalWorth() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

    

