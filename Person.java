package code.assignment2;

import java.util.*;

public class Person {
    String name="";
    int age=18;
    public Person(String name){
        this.name=name;
    }
    public Person(String name, int age){
        this.name=name;
        this.age=age;
    }
    void display(){
        System.out.println("The name is:"+name);
        System.out.println("The age is:"+age);
    }
    public static void main(String args[]){
        String name="";
        int age=0;
       Scanner in=new Scanner(System.in);
       System.out.println("Enter the name and age");
       name=in.nextLine();
       age=in.nextInt();
       Person obj;
       if(age!=18) {
           obj = new Person(name, age);
       }
       else{
           obj=new Person(name);
       }
        obj.display();
    }
}
