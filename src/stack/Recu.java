package stack;

public class Recu {
    public static void recurSum(int i,int n,int sum) {
        if(i==n){
            sum+=i;
            System.out.println(sum);
            return;
        }
        sum+=i;
        recurSum(i+1,n,sum);
    }
    public static void main(String[] args) {
        int n=5;
        recurSum(1,5,0);
    }
}
