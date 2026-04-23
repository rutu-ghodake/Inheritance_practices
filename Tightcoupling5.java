/*Q5.Create a class Remainder extending Value and overriding getResult()
 to return the remainder when x is divided by y.
Create a Compute class that accepts only a Remainder object and displays the result.
Input : Enter numbers: 17 5
Output : Remainder is 2*/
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

class Remainder extends Value
{
	Remainder(int x,int y)
	{
		super(x,y);
	}
	int getResult()
	{
		int rem=x%y;
		return rem;
	}
}
 class Compute
 {
	 void printresult(Remainder r)
	 {
		 System.out.println("Remainder:"+r.getResult());
	 }
 }
 
 public class Tightcoupling5
 {
	 public static void main(String args[])
	 {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter the value of 'x':");
		 int x=sc.nextInt();
		 
		 System.out.println("Enter the value of 'y':");
		 int y=sc.nextInt();
		 
		 Remainder r=new Remainder(x,y);
		 Compute c=new Compute();
		 c.printresult(r);
	 }
 }
