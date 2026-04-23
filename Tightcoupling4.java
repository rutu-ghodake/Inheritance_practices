/*Q4.Create a class Average that extends Value and overrides getResult()
to return the integer average of x and y.
Create a class Evaluate that accepts only an Average object and prints the result.
Input : Enter numbers: 20 30
Output : Average is 25*/
import java.util.*;
class Value
{
	int x,y;
	Value(int x,int y)
	{
		this.x=x;
		this.y=y;
	}
	int getResult()
	{
		return 0;
	}
}

class Average extends Value
{
	Average(int x,int y)
	{
		super(x,y);
	}
	int getResult()
	{
		return (x+y)/2;
	}
}

class Evaluate
{
	void printresult(Average a)
	{
		System.out.println("Average of two value:"+a.getResult());
	}
}

public class Tightcoupling4
{
	public static void main(String args [])
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the value of'x'");
		int x=sc.nextInt();
		
		System.out.println("Enter the value of'y'");
		int y=sc.nextInt();
		
		Average a=new Average(x,y);
		Evaluate e=new Evaluate();
		e.printresult(a);
		
	}
}
