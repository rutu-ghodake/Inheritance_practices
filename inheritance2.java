/*2.Question:
 Create a class BankAccount with a method calculateInterest().
 Create subclasses SavingsAccount (interest rate 5%) and CurrentAccount (interest rate 3%).
 Calculate interest for different account types and display it.
Explanation:
 This tests inheritance with customized implementations in child classes.*/
import java.util.*;
class BankAccount 
{
    double balance;

    BankAccount(double balance) 
	{
        this.balance = balance;
    }
    double calculateInterest()
	{
        return 0; 
    }
}

// 5% interest
class SavingsAccount extends BankAccount
 {

    SavingsAccount(double balance)
	{
        super(balance);
    }
    double calculateInterest()
	{
        return balance * 0.05;   // 5%
    }
}

//3% interest
class CurrentAccount extends BankAccount
 {

    CurrentAccount(double balance)
	{
        super(balance);
    }
    double calculateInterest() 
	{
        return balance * 0.03;   // 3%
    }
}

public class inheritance2
 {
    public static void main(String[] args)
	{

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter balance for Savings Account: ");
        double bal1 = sc.nextDouble();
        BankAccount s1 = new SavingsAccount(bal1);

        System.out.print("Enter balance for Current Account: ");
        double bal2 = sc.nextDouble();
        BankAccount c1 = new CurrentAccount(bal2);

        // results
        System.out.println("\nInterest for Savings Account: " + s1.calculateInterest());
        System.out.println("Interest for Current Account: " + c1.calculateInterest());
    }
}
