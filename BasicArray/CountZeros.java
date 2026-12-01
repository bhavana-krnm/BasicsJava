package BasicArray;

public class CountZeros{
    public static void main(String[] args){
        int[] arr={0,10,0,20,30,0};
        int count=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                count++;
            }
        }

        System.out.println("Number of zeros: "+count);
    }
}