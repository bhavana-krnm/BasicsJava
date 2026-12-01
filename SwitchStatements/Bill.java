package SwitchStatements;

import java.util.Scanner;

public class Bill {
    public static void main(String[] args) {
        System.out.println("1.Chicken Biryani --> Rs.200/- ");
        System.out.println("2.Gongura Mutton Biryani --> Rs.390/- ");
        System.out.println("3.Hyd Dum Biryani --> Rs.250/- ");
        System.out.println("4.Mutton Biryani --> Rs.350/- ");
        System.out.println("5.Fish Biryani --> Rs.300/- ");
        System.out.println("6.Prawn Biryani --> Rs.400/- ");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your choice:");
        int a=sc.nextInt();
        System.out.println("Enter Quantity:");
        int quantity=sc.nextInt();
        double bill;
        switch(a){
            case 1:
                bill=200*quantity;
                System.out.println("Bill Amount="+bill);
                break;
            case 2:
                bill=390*quantity;
                System.out.println("Bill Amount="+bill);
                break;
            case 3:
                bill=250*quantity;
                System.out.println("Bill Amount="+bill);
                break;
            case 4:
                bill=350*quantity;
                System.out.println("Bill Amount="+bill);
                break;
            case 5:
                bill=300*quantity;
                System.out.println("Bill Amount="+bill);
                break;
            case 6:
                bill=400*quantity;
                System.out.println("Bill Amount="+bill);
                break;
            default:
                System.out.println("Invalid Choice!");   
        }
    }
}
