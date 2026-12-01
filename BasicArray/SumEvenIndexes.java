package BasicArray;
import java.util.Scanner;

public class SumEvenIndexes {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n=sc.nextInt();
        int[] a=new int[n];
        int sum=0;

        System.out.println("Enter array elements:");
        for(int i=0;i<n;i++)
            a[i]=sc.nextInt();

        for(int i=0;i<n;i+=2)
            sum+=a[i];

        System.out.println("Sum of even indexes="+sum);
        sc.close();
    }
}