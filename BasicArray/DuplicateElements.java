package BasicArray;

public class DuplicateElements{
    public static void main(String[] args){
        int[] arr={10,20,30,20,40,10,50};

        System.out.println("Duplicate elements:");

        for(int i=0;i<arr.length;i++){
            int count=0;

            for(int j=0;j<i;j++){
                if(arr[i]==arr[j]){
                    count++;
                    break;
                }
            }

            if(count==0){
                for(int j=i+1;j<arr.length;j++){
                    if(arr[i]==arr[j]){
                        System.out.print(arr[i]+" ");
                        break;
                    }
                }
            }
        }
    }
}