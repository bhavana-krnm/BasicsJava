package BasicArray;

public class SeparatePositiveNegative{
    public static void main(String[] args){
        int[] arr={10,-20,30,-40,50,0};
        int[] positive=new int[arr.length];
        int[] negative=new int[arr.length];
        int p=0,n=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                positive[p]=arr[i];
                p++;
            }
            else if(arr[i]<0){
                negative[n]=arr[i];
                n++;
            }
        }

        System.out.println("Positive elements:");

        for(int i=0;i<p;i++){
            System.out.print(positive[i]+" ");
        }

        System.out.println("\nNegative elements:");

        for(int i=0;i<n;i++){
            System.out.print(negative[i]+" ");
        }
    }
}