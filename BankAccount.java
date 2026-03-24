public class BankAccount {

    private String firstName;
    private String lastName;
    private int accountID;
    protected double balance;

    public BankAccount() {
        balance = 0.0;
    }

    public void addFunds(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid amount.");
        }
    }

    public void takeFunds(double amount) {
        if (amount > 0) {
            balance -= amount;
        } else {
            System.out.println("Invalid amount.");
        }
    }

    public String fetchFirstName() {
        return firstName;
    }

    public void updateFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String fetchLastName() {
        return lastName;
    }

    public void updateLastName(String lastName) {
        this.lastName = lastName;
    }

    public int fetchAccountID() {
        return accountID;
    }

    public void updateAccountID(int accountID) {
        this.accountID = accountID;
    }

    public double fetchBalance() {
        return balance;
    }

    public void showSummary() {
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Account ID: " + accountID);
        System.out.println("Balance: $" + balance);
    }
}