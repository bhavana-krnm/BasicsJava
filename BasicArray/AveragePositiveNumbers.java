package BasicArray;

public class AveragePositiveNumbers{
    public static void main(String[] args){
        int[] arr={10,-5,20,0,30};
        int sum=0;
        int count=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                sum=sum+arr[i];
                count++;
            }
        }

        if(count>0){
            double avg=(double)sum/count;
            System.out.println("Average: "+avg);
        }
        else{
            System.out.println("No positive numbers");
        }
    }
}