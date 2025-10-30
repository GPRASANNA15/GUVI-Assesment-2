package code.assignment2;

import java.util.*;

public class Account {
    int bal=0;
    public Account()
    {
     System.out.println("Deposit the Amount to Enable the Withdraw");
    }
    public Account( int balance)
    {
        this.bal=balance;
    }
    void deposit(int amount){
        bal+=amount;
    }
    void withdraw(int amount){
        if(amount<=bal)
                bal-=amount;
        if(bal==0){
            bal=100;
            amount=amount-bal;
            System.out.println("The Balance is:"+bal);
            System.out.println("The amount is "+amount);
            System.out.println("100 is deducted to ensure account stays with minimum balance");
            }else {
            System.out.println("The Balance is:"+bal);
            System.out.println("The amount is"+amount);
        }}

    public static void main(String args[]){
        Account obj=new Account();
        int amount=0,balance=0;
        String choice="";
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the Deposit Amount:");
        balance=in.nextInt();
        Account obj1=new Account(balance);
            System.out.println("Enter the choice:'Deposit'|'withdraw'");
            choice= in.next();
            if(choice.equals("Deposit")){
                System.out.println("Enter the Amount to Deposit");
                amount=in.nextInt();
                obj1.deposit(amount);
            }
            else{
                System.out.println("enter the amount to withdraw:");
                amount=in.nextInt();
                obj.withdraw(amount);
            }
    }
}
