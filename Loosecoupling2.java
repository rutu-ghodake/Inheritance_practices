/*Q2. Scenario:
A geometry tool calculates the area of either Circle or Rectangle.
 You must use one parent class 'Shape' so that the main code can switch shapes easily (loose coupling).
Requirement:Parent: Shape
Child classes: Circle, Rectangle
Using parent reference, calculate area based on user input.
Input : Shape: Circle 
Radius : 5
Output : Area of Circle: 78.5
Explanation:
Write code where:
Shape s = new Circle();
Changing between shapes should not require changing the main logic, achieving loose coupling.*/
import java.util.*;
class Shape
{
	double area()
	{
		return 0;
	}
}
class Circle extends Shape
{
	double r;
	Circle(double r)
	{
		this.r=r;
	}
	double area()
	{
		return 3.14*r*r;
	}
}
class Rectangle extends Shape
{
	double l,b;
	Rectangle(double l,double b)
	{
		this.l=l;
		this.b=b;
	}
	double area()
	{
		return l*b;
	}
}
public class Loosecoupling2
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
        Shape s;   
        System.out.println("Choose Shape:");
        int ch = sc.nextInt();
        if (ch == 1)
        {
            System.out.println("Enter Radius:");
            double r = sc.nextDouble();
            s = new Circle(r);
            System.out.println("Area of Circle: " + s.area());
        }
        else
        {
            System.out.println("Enter Length:");
            double l = sc.nextDouble();
            System.out.println("Enter Breadth:");
            double b = sc.nextDouble();
            s = new Rectangle(l, b);
            System.out.println("Area of Rectangle: " + s.area());
        }
		
	}
}