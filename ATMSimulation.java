import java.util.Scanner;

public class ATMSimulation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account acc = new Account(12345, 1111, 5000);
        ATMservice atm = new  ATMservice(acc);

        int attempts = 0;
boolean isAuthenticated = false;

while (attempts < 3) {
    System.out.print("Enter PIN: ");
    int enteredPin = sc.nextInt();

    if (atm.verifyPin(enteredPin)) {
        isAuthenticated = true;
        break;
    } else {
        System.out.println("Incorrect PIN");
        attempts++;
    }
}

if (!isAuthenticated) {
    System.out.println("Account Locked. Too many attempts.");
    return;
}


        while (true) {
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    atm.checkBalance();
                    break;
                case 2:
                    System.out.print("Enter amount: ");
                    double depositAmount = sc.nextDouble();
                    atm.deposit(depositAmount);
                    break;
                case 3:
                    System.out.print("Enter amount: ");
                    double withdrawAmount = sc.nextDouble();
                    atm.withdraw(withdrawAmount);
                    break;
                case 4:
                    System.exit(0);
            }
        }
    }
}
