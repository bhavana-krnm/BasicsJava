package NumberBased;

public class Armstrong1To1000{
    public static void main(String[] args){
        for(int n=1;n<=1000;n++){
            int temp=n;
            int count=0;
            int sum=0;

            while(temp>0){
                count++;
                temp=temp/10;
            }

            temp=n;

            while(temp>0){
                int digit=temp%10;
                int power=1;

                for(int i=1;i<=count;i++){
                    power=power*digit;
                }

                sum=sum+power;
                temp=temp/10;
            }

            if(sum==n){
                System.out.println(n);
            }
        }
    }
}