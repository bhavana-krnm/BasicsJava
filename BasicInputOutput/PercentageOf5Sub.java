package BasicInputOutput;

import java.util.Scanner;

class PercentageOf5Sub{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 5 Sub marks:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();
        int e=sc.nextInt();
        double percentage=((a+b+c+d+e)/500.0)*100;
        System.out.println("Percentage of 5 sub marks: "+percentage);
    }
}