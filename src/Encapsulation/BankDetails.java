package Encapsulation;

class Account {
    private String accountholder;
    private double balance;

    public String getAccountholder()
    {
        return accountholder;
    }

    public void setAccountholder(String accountholder)
    {
        this.accountholder = accountholder;
    }

    public double getBalance()
    {
        return balance;
    }

    public void setBalance(double balance)
    {
        this.balance = balance;
    }

    public void deposit(double amount)
    {
      balance = balance + amount;
        System.out.println("you have deposited "+ amount + " Rs. ");
        System.out.println("now balance is: " + getBalance() + " Rs. ");
    }

    public void withdraw(double amount)
    {
      balance = balance - amount;
        System.out.println("you have withdraw " + amount + " Rs. ");
        System.out.println("now balance is: " + getBalance() + " Rs. ");
    }
}



public class BankDetails {

    public static void main(String[] args) {

        Account obj = new Account();
        obj.setAccountholder("sara");
        obj.deposit(1000);
        obj.withdraw(500);

    }
}
