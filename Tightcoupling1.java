/*Q1.Create a class Compare that extends a base class Value and overrides getResult()
 to return the greater of the two numbers.
Create another class Check that accepts only a Compare object and displays the result.
Demonstrate tight coupling by passing only Compare object to Check.
Input : Enter numbers: 12 7
Output : Greater number is 12*/
import java.util.*;
// Base class
class Value {
    int a, b;

    void setValues(int a, int b) {
        this.a = a;
        this.b = b;
    }

    int getResult() {
        return 0; // to be overridden
    }
}

// Derived class
class Compare extends Value {
    @Override
    int getResult() {
        return (a > b) ? a : b;
    }
}

// Class tightly coupled with Compare
class Check {
    void display(Compare c) {
        System.out.println("Greater number is " + c.getResult());
    }
}

// Main class
public class Tightcoupling1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter numbers: ");
        int x = sc.nextInt();
        int y = sc.nextInt();

        Compare cmp = new Compare();
        cmp.setValues(x, y);

        Check chk = new Check();
        chk.display(cmp);   // tight coupling: only Compare object allowed
    }
}
