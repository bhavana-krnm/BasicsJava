package BasicInputOutput;

import java.util.Scanner;

class Cubevolume{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter side:");
        double s=sc.nextDouble();
        double volume=s*s*s;
        System.out.println("Volume of a cube:"+volume);
    }
}