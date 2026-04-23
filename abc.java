import java.util.*;
public class abc
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		int sum=0;
		sum=num%10;
		sum=num/10;
		sum=num%10;
		sum=num/10;
		sum=num%10;
		System.out.println("sum:"+sum);
	}
}