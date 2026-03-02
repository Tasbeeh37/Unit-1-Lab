import java.util.Scanner;

public class ATM 
{ 
    static Scanner in = new Scanner(System.in);
    static int password = 1234;
    static int balance = 7500;
    
    public static void main(String[] args) 
    {
        int pwd = getPassword();

        if(checkPassword(pwd))
        {
            int amount = getAmount();

            if(checkBalance(amount))
            {
                withdrawCash(amount);
            }
            else
            {
                System.out.println("Insufficient funds");
            }

            displayBalance();
        }
        else
        {
            System.out.println("Invalid Password");
        }
    }

    public static int getPassword()
    {
        System.out.println("Enter password:");
        return in.nextInt();
    }

    public static boolean checkPassword(int pwd)
    {
        return pwd == password;
    }

    public static int getAmount()
    {
        System.out.println("Enter amount:");
        return in.nextInt();
    }

    public static boolean checkBalance(int amount)
    {
        return amount <= balance;
    }

    public static void withdrawCash(int amount)
    {
        balance = balance - amount;
    }

    public static void displayBalance()
    {
        System.out.println("Balance = " + balance);
    }
}