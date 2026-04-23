/*Q3.Create a class SquareSum extending Value and overriding getResult() to return
 (x + y) * (x + y) (square of sum).
Create a Display class that accepts only a SquareSum object.
Input : Enter values: 3 2
Output : Square of sum is 25*/
import java.util.*;
class Value
{
	int a,b;
	Value(int a,int b)
	{
		this.a=a;
		this.b=b;
	}
	int getResult()
	{
		return 0;
	}
}
class Square_sum extends Value
{
	Square_sum(int a,int b)
	{
		super(a,b);
	}
	int getResult()
	{
		return (a + b) * (a + b);
	}
}
class display
{
	void printresult(Square_sum s)
	{
		System.out.println("square_sum:"+s.getResult());
	}
}

public class Tightcoupling3
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the value of 'a':");
		int a=sc.nextInt();
		
		System.out.println("Enter the value of 'b':");
		int b=sc.nextInt();
		
		Square_sum s=new Square_sum(a,b);
		display d=new display();
		d.printresult(s);
		
	}
}

