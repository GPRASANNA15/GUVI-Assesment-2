package code.assignment2.Q4;

import java.util.Scanner;

public class Employee extends person {
    int employeeID;
    double salary;
    public Employee(String name, int age,int employeeID,double salary){
        super(name,age);
        this.employeeID=employeeID;
        this.salary=salary;
    }
    void display()
    {
        System.out.println("The employee Details are:"+"\n"+"Name:"+name+"\n"+"Age:"+age+"\n"+"Employee ID:"+employeeID+"\n"+"Salary:"+(int)salary);
    }
    public static void main(String args[]){
        int age,employeeID;
        double salary;
        String name;
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the name ,age,employeeID,salary");
        name=in.next();
        age=in.nextInt();
        employeeID=in.nextInt();
        salary=in.nextDouble();
        Employee emp=new Employee(name,age,employeeID,salary);
        emp.display();
    }

}
