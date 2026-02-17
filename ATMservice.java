public class ATMservice {

    Account account;

    public ATMservice(Account account) {
        this.account = account;
    }

    public boolean verifyPin(int enteredPin) {
        return account.getPin() == enteredPin;
    }

    public void checkBalance() {
        System.out.println("Balance: " + account.getBalance());
    }

   public void deposit(double amount) {
    account.setBalance(account.getBalance() + amount);
    System.out.println("Rupees " + amount + " Deposited Successfully");
    System.out.println("Updated Balance: " + account.getBalance());
}

    public void withdraw(double amount) {
        if (amount <= account.getBalance()) {
            account.setBalance(account.getBalance() - amount);
            System.out.println("Transaction Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}
