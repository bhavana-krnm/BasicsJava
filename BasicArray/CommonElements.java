package BasicArray;

public class CommonElements{
    public static void main(String[] args){
        int[] a={10,20,30,40};
        int[] b={20,30,50,60};

        System.out.println("Common elements:");

        for(int i=0;i<a.length;i++){
            int count=0;

            for(int j=0;j<i;j++){
                if(a[i]==a[j]){
                    count++;
                    break;
                }
            }

            if(count==0){
                for(int j=0;j<b.length;j++){
                    if(a[i]==b[j]){
                        System.out.print(a[i]+" ");
                        break;
                    }
                }
            }
        }
    }
}