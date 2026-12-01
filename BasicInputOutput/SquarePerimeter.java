package BasicInputOutput;

import java.util.Scanner;

public class SquarePerimeter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter side:");
        double s=sc.nextDouble();
        double perimeter=4*s;
        System.out.println("Perimeteer of square:"+perimeter);
    }
}