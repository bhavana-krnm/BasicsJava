package BasicInputOutput;

import java.util.Scanner;

class GSTCalculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Product Price: ");
        double productPrice = sc.nextDouble();
        System.out.print("Enter GST Percentage: ");
        double gstPer = sc.nextDouble();
        double gstAmount = (productPrice*gstPer)/100;
        double finalAmount = productPrice+gstAmount;
        System.out.println("Product Price: " +productPrice);
        System.out.println("GST Amount: " +gstAmount);
        System.out.println("Final Amount: " +finalAmount);
    }
}
