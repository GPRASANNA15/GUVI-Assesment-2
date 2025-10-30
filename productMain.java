package code.assignment2.Q2;

import java.util.Scanner;

public class productMain {
    void findMaxPrice(Product[] product){
      int maxPrice=product[0].price;
      int pid=product[0].pid;
      for(int i=0;i<5;i++){
          if(product[i].price>maxPrice){
              maxPrice=product[i].price;
              pid=product[i].pid;
          }
         }
        System.out.println("The Max Price is:"+maxPrice);
    }
     void findCost(Product[] product){
        int totalAmount=0;
        for(int i=0;i<5;i++){
            totalAmount=product[i].price*product[i].quantity;
            System.out.println("The Total Amount Spent on Product"+(i+1)+"is"+totalAmount);
        }
     }
    public static void main(String args[]){
     int pid,quantity,price;
     Scanner in=new Scanner(System.in);
     Product[] product=new Product[5];
     for(int i=0;i<5;i++){
         System.out.println("Enter the Details of Product"+(i+1)+":");
         pid=in.nextInt();
         quantity= in.nextInt();
         price=in.nextInt();
         product[i]=new Product(pid,quantity,price);
     }
     productMain obj=new productMain();
     obj.findMaxPrice( product);
     obj.findCost(product);
    }
}
