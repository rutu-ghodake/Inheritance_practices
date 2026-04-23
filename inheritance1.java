/*1.Question:Create a base class Employee with fields name and salary.
 Create subclasses Manager and Developer.
The manager gets a 20% bonus on salary.
The developer gets a 10% bonus.
 Write a program to calculate and display the total salary (base + bonus) for each employee.
Explanation:This tests how to use inheritance to share fields/methods and 
override logic for bonus calculations.*/
import java.util.*;
class Employee
{
	String name;
	int salary;
	Employee(String name,int salary)
	{
		this.name=name;
		this.salary=salary;
	}
	double gettotalsalary()
	{
		return salary;
	}
}
class manager extends Employee
{
	manager(String name,int salary)
	{
		super(name,salary);
	}
	double gettotalsalary()
	{
		double bonus=salary+salary*0.20;
		
		return bonus;
	}
}
class developer extends Employee
{
	developer(String name,int salary)
	{
		super (name,salary);
	}
	double gettotalsalary()
	{
		double bonus1=salary+salary*0.10;
		
		return bonus1;
	}
}
public class inheritance1
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the manager name:");
		String mname=sc.nextLine();
		
		System.out.println("Enter the manager salary:");
		int msalary=sc.nextInt();
		
		System.out.println("Enter the developer name:");
		String dname=sc.next();
		
		System.out.println("Enter the developer salary:");
		int dsalary=sc.nextInt();
		
		manager m = new manager(mname, msalary);
        developer d = new developer(dname, dsalary);
		
		System.out.println("Salary Details ");
        System.out.println("Manager: " + m.name + " | Total Salary = " + m.gettotalsalary());
        System.out.println("Developer: " + d.name + " | Total Salary = " + d.gettotalsalary());
	}
}

