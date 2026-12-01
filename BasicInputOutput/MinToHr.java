package BasicInputOutput;

import java.util.Scanner;

public class MinToHr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter min:");
        int min=sc.nextInt();
        int hr=min/60;
        int rem_min=min%60;
        System.out.println("Hours="+hr);
        System.out.println("Remaining Min="+rem_min);
    }
}