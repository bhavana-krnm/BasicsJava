package SwitchStatements;

import java.util.Scanner;

public class Area {
    public static void main(String[] args) {
        System.out.println("1. Circle \n2. Rectangle \n3. Triangle");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your Choice:");
        int a=sc.nextInt();
        double area;
        switch (a) {
            case 1:
                System.out.println("Enter radius:");
                double r=sc.nextDouble();
                area=3.14*r*r;
                System.out.println("Area of Circle = "+area);
                break;
            case 2:
                System.out.println("Enter length:");
                double l=sc.nextDouble();
                System.out.println("Enter breadth:");
                double b=sc.nextDouble();
                area=l*b;
                System.out.println("Area of Rectangle = "+area);
                break;
            case 3:
                System.out.println("Enter base:");
                double c=sc.nextDouble();
                System.out.println("Enter height:");
                double h=sc.nextDouble();
                area=(c*h)/2;
                System.out.println("Area of Triangle = "+area);
                break;
            default:
                System.out.println("Invalid Choice!");
                break;
        }
    }
}
