public class Main {
    public static void main(String[] args) {

        CheckingAccount acc = new CheckingAccount(2.0);

        acc.updateFirstName("Gerardo");
        acc.updateLastName("Diaz");
        acc.updateAccountID(98765);

        acc.addFunds(100);
        acc.showAccountDetails();

        System.out.println("-----");

        acc.handleWithdrawal(40);
        acc.showAccountDetails();

        System.out.println("-----");

        acc.handleWithdrawal(100);
        acc.showAccountDetails();
    }
}