
package vu.accountsuml;


    // UML: CurrentAccount extends Account
public class CurrentAccount extends Account {
    // Private attribute (-) for the overdraft safety net
    private double overdraftLimit;

    // Public constructor (+)
    public CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    // Part C Requirement: withdraw may take balance negative up to the overdraft limit
    @Override
    public boolean withdraw(double amount) {
        // Example: balance is 100, overdraft is 200. Max purchasable capacity is 300.
        if (amount > 0 && (this.balance + this.overdraftLimit) >= amount) {
            this.balance -= amount;
            return true; // Withdrawal approved (balance can turn negative)
        }
        return false; // Refused: Exceeds overdraft allowance limit
    }

    // Public getter for the overdraft limit if needed
    public double getOverdraftLimit() {
        return this.overdraftLimit;
    }
}

    

