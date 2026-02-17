# ATM Simulation System (Java)

This project is a console-based ATM Simulation System that I built using Java as part of my Syntecxhub internship task (Week 2).

The main goal of this project was to understand how real-world ATM systems work and how to implement them using Object-Oriented Programming concepts in Java. I structured the project using multiple classes to keep the code clean and organized.

In this system, a user must first enter the correct PIN to access the ATM menu. The user gets only 3 attempts to enter the correct PIN. After successful verification, the following operations can be performed:

- Check account balance
- Deposit money
- Withdraw money (with balance validation)
- Exit the system

I used three separate classes to organize the project properly:

1. Account.java  
   This class stores the account details like account number, PIN, and balance. I used getter and setter methods to maintain encapsulation.

2. ATMservice.java  
   This class handles all the ATM operations such as verifying the PIN, depositing money, withdrawing money, and checking the balance. The business logic is kept here.

3. ATMSimulation.java  
   This is the main class. It handles user input, menu display, and overall program flow.

I made sure to:
- Limit PIN attempts to 3
- Validate withdrawal so balance does not go negative
- Use encapsulation instead of directly accessing variables
- Keep the program structured and readable

How to run the project:

1. Open the project folder in VS Code or any Java IDE.
2. Compile all files:
   javac *.java
3. Run the program:
   java ATMSimulation

This project helped me improve my understanding of:
- Object-Oriented Programming
- Encapsulation
- Modular programming using multiple classes
- Real-world logic implementation

This project is created for learning and internship purposes.
