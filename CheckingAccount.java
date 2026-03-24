public class CheckingAccount extends BankAccount {

    private double interestRate;

    public CheckingAccount(double interestRate) {
        super();
        this.interestRate = interestRate;
    }

    public void handleWithdrawal(double amount) {
        if (amount > balance) {
            balance -= (amount + 30);
            System.out.println("Overdraft fee applied.");
        } else {
            balance -= amount;
        }

        System.out.println("Balance: $" + balance);
    }

    public void showAccountDetails() {
        showSummary();
        System.out.println("Interest Rate: " + interestRate + "%");
    }

    public double fetchInterestRate() {
        return interestRate;
    }

    public void updateInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
}