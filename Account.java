public class Account{
    int accNumber;
    private int pin;
    private double balance;

    public Account ( int accNumber, int pin, double balance){
        this.accNumber = accNumber;
        this.pin = pin;
        this.balance= balance;
    }
    public int getPin() {
    return pin;
    }

    public double getBalance() {
    return balance;
        }   

    public void setBalance(double balance) {
    this.balance = balance;
    }

}