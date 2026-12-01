package BasicInputOutput;

import java.util.Scanner;

class ProductPrice{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Quantity:");
        int quantity=sc.nextInt();
        System.out.println("Enter Unit Price:");
        double unitPrice=sc.nextDouble();
        double price=quantity*unitPrice;
        System.out.println("Quantity="+quantity);
        System.out.println("Unit Price="+unitPrice);
        System.out.println("Price="+price);
    }
}