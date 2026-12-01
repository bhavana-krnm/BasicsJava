package BasicInputOutput;

import java.util.Scanner;

class BillAmount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter amount:");
        double amount = sc.nextDouble();

        System.out.print("Enter discount percentage: ");
        double discountPer = sc.nextDouble();

        double discount = (amount * discountPer) / 100;
        double Bill = amount - discount;

        System.out.println("Original amount: " + amount);
        System.out.println("DiscountAmount: " + discount);
        System.out.println("DiscountPercentage: " + discountPer);
        System.out.println("Final Bill: " + Bill);
    }
}