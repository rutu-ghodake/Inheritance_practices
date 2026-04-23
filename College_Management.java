/*Q1.Problem Statement :
Write a Java program to design a College Management System using the concept of inheritance.
The system should maintain and process details of both Students and Faculty members.
----------------------------------------------------------------------------------------
Use one parent class and two child classes, and perform ten sequential
 operations related to student and faculty management.
 ---------------------------------------------------------------------------------------
Class Structure:
Parent Class – Person
Data Members:
 int id, String name, String address, String contactNo
Member Methods:
addDetails() – Accept and store basic person details.
displayDetails() – Display details of a person.
updateAddress() – Update the address of a person.
deleteContact() – Update contact number.
showBasicInfo() – Display ID, name, and contact number.
----------------------------------------------------------------------------------------
Child Class 1 – Student extends Person
Additional Data Members:
String courseName, int marks[3], double percentage
Additional Methods:
    6. enterMarks() – Accept marks of three subjects.
    7. calculatePercentage() – Calculate and store percentage based on marks.
	-------------------------------------------------------------------------------
Child Class 2 – Faculty extends Person
Additional Data Members:
String subject, double salary, int experience
Additional Methods:
   8. assignSubject() – Assign subject to faculty.
   9. calculateIncrement() – Increase salary by 10% if experience is greater than 5 years.
  10. displayFacultyInfo() – Display faculty’s subject, salary, and experience.
  -------------------------------------------------------------------------------------
Operations to Perform (Sequentially):
Add student details using addDetails() method.
Enter marks for three subjects using enterMarks().
Calculate and store the student’s percentage using calculatePercentage().
Update the student’s contact number using updateContact().
Display all details of the student using displayDetails().
Add faculty details using the addDetails() method.
Assign subject to faculty using assignSubject().
Calculate salary increment for the faculty using calculateIncrement().
Delete the faculty’s address using deleteAddress().
Display complete faculty information using displayFacultyInfo().
--------------------------------------------------------------------------------------------
Instructions:
Use constructors in all classes for initialization.
Use the super keyword to call parent constructors in child classes.
Apply method overriding for displayDetails() to show specific outputs for each child class.
Perform all 10 operations sequentially in the main() method.
Do not use collections; use arrays or primitive variables only.*/
import java.util.*;
class Person
{
    int id;
    String name;
    String address;
    String contactNo;

    Person(int id, String name, String address, String contactNo)
    {
        this.id = id;
        this.name = name;
        this.address = address;
        this.contactNo = contactNo;
    }

    void addDetails(int id, String name, String address, String contactNo)
    {
        this.id = id;
        this.name = name;
        this.address = address;
        this.contactNo = contactNo;
    }

    void updateAddress(String newAddress)
    {
        this.address = newAddress;
    }

    void deleteContact()
    {
        this.contactNo = "Not Available";
    }

    void showBasicInfo()
    {
        System.out.println("ID : " + id);
        System.out.println("Name : " + name);
        System.out.println("Address : " + address);
        System.out.println("Contact No : " + contactNo);
    }

    void displayDetails()
    {
        showBasicInfo();
    }
}

class Student extends Person
{
    String courseName;
    int marks[] = new int[3];
    double percentage;

    Student(int id, String name, String address, String contactNo, String courseName)
    {
        super(id, name, address, contactNo);
        this.courseName = courseName;
    }

    void enterMarks(int m1, int m2, int m3)
    {
        marks[0] = m1;
        marks[1] = m2;
        marks[2] = m3;
    }

    void calculatePercentage()
    {
        int total = marks[0] + marks[1] + marks[2];
        percentage = total / 3.0;
    }
    void displayDetails()
    {
        System.out.println("- STUDENT DETAILS -");
        //super.displayDetails();
        System.out.println("Course Name : " + courseName);
        System.out.println("Marks : " + marks[0] + ", " + marks[1] + ", " + marks[2]);
        System.out.println("Percentage : " + percentage);
    }
}

class Faculty extends Person
{
    String subject;
    double salary;
    int experience;

    Faculty(int id, String name, String address, String contactNo, double salary, int experience)
    {
        super(id, name, address, contactNo);
        this.salary = salary;
        this.experience = experience;
    }

    void assignSubject(String subject)
    {
        this.subject = subject;
    }

    void calculateIncrement()
    {
        if (experience > 5)
        {
            salary = salary + (salary * 0.10);
        }
    }

    void deleteAddress()
    {
        this.address = "Address Not Available";
    }

    void displayDetails()
    {
        System.out.println("- FACULTY DETAILS -");
        //super.displayDetails();
        System.out.println("Subject : " + subject);
        System.out.println("Salary : " + salary);
        System.out.println("Experience : " + experience);
    }
}

public class College_Management
{
    public static void main(String x[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER STUDENT DETAILS:");
        System.out.print("ID: ");
        int sid = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String sname = sc.nextLine();

        System.out.print("Address: ");
        String saddress = sc.nextLine();

        System.out.print("Contact No: ");
        String scontact = sc.nextLine();

        System.out.print("Course Name: ");
        String course = sc.nextLine();

        Student s = new Student(sid, sname, saddress, scontact, course);

        System.out.print("Enter Mark 1: ");
        int m1 = sc.nextInt();
        System.out.print("Enter Mark 2: ");
        int m2 = sc.nextInt();
        System.out.print("Enter Mark 3: ");
        int m3 = sc.nextInt();

        s.enterMarks(m1, m2, m3);
		
        s.calculatePercentage();

        sc.nextLine();
        System.out.print("Update Student Contact: ");
        s.contactNo = sc.nextLine();
        s.displayDetails();

        System.out.println("ENTER FACULTY DETAILS:");
        System.out.print("ID: ");
        int fid = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String fname = sc.nextLine();

        System.out.print("Address: ");
        String faddress = sc.nextLine();

        System.out.print("Contact No: ");
        String fcontact = sc.nextLine();

        System.out.print("Salary: ");
        double salary = sc.nextDouble();

        System.out.print("Experience (years): ");
        int exp = sc.nextInt();
        sc.nextLine();

        Faculty f = new Faculty(fid, fname, faddress, fcontact, salary, exp);

        System.out.print("Assign Subject: ");
        String subject = sc.nextLine();
        f.assignSubject(subject);

        f.calculateIncrement();
        f.deleteAddress();

        f.displayDetails();
    }
}
