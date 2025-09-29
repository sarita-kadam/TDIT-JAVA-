package Encapsulation;

import java.util.Scanner;

class BankAccount {

    private String accountHolder;
    private double balance;
    private int pin;

    // constructor
    public BankAccount(String accountHolder, double balance, int pin) {
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.pin = pin;
    }

    // getBalance method
    public double getBalance(int enteredpin) {
        if (enteredpin == pin)
        {
            return balance;
        }
        else
        {
            System.out.println("Wrong PIN!");
            return 0;
        }
    }

    //Deposit Method
    public void deposit(double amount) {
        if(amount > 0){
            balance += amount;
            System.out.println(amount + " deposited");
        }
        else {
            System.out.println("Invalid Amount");
        }
    }

    // Withdraw Method
    public void withdraw(double amount,int enteredpin){
        if (enteredpin == pin) //Checks if the entered PIN is correct.
        {
            if(amount > 0 && amount <= balance){
                balance = balance -= amount;
                System.out.println( amount + " debited");
            }
            else
            {
                System.out.println("Invalid Amount!");
            }
            }
        else
        {
            System.out.println("Wrong PIN!");
        }
        }
    }

public class BankDetails {

    public static void main(String[] args) {

        BankAccount obj = new BankAccount("sarita",5000,1234);
        obj.getBalance(1234);                                                     // check balance enter pin (wrong pin)
        System.out.println(obj.getBalance(1234));                                 // Check balance with correct PIN

        obj.deposit(2000);// deposit 2000

        obj.withdraw(300,1234);                                           //withdraw 300 with correct PIN o/p = 300

        obj.withdraw(1000,1121);                                          //withdraw & (wrong pin) can not withdraw

        System.out.println("Available Balance is : " +  obj.getBalance(1234));                                  // Correct PIN → balance = 4700



        BankAccount obj1 = new BankAccount("sara",6000,5678);
        obj1.getBalance(5678);
        System.out.println(obj1.getBalance(5678));

        obj1.deposit(1000);

        obj1.withdraw(2000,5678);

        System.out.println("Available Balance is : " + obj1.getBalance(5678));

    }
}
