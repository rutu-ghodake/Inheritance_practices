/*Q2.Create a class Difference that extends Value and overrides getResult()
 to return the absolute difference between x and y.
Create a Processor class that accepts only Difference object and prints the result.
Input : Enter numbers: 25 10
Output : Difference is 15*/
import java.util.*;
// Base class
class Value
 {
    int x, y;

    Value(int x, int y)
	{
        this.x = x;
        this.y = y;
    }

    int getResult()
	{
        return 0; // to be overridden
    }
}

// Child class
class Difference extends Value
 {

    Difference(int x, int y)
	{
        super(x, y);
    }

    @Override
    int getResult()
	{
        if (x > y)
            return x - y;
        else
            return y - x;
    }
}

// Processor class (tight coupling)
class Processor
 {
    void printResult(Difference d)
	{
        System.out.println("Difference is " + d.getResult());
    }
}

// Main class
public class Tightcoupling2
 {
    public static void main(String[] args)
	{
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        Difference diff = new Difference(a, b);
        Processor p = new Processor();
        p.printResult(diff);
    }
}
