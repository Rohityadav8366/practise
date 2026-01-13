package Test1;

import java.util.Scanner;

public class Method {
    public static void prim(int n){
        int count=0;
        if(n==1){
            System.out.println("1 is co-prime no ");
        }
        else {
        for(int i=2;i<=n/2;i++){
            if(n%i==0){
                count++;
            }
        }}
        if(count==0){
            System.out.println("prime no: "+n);
        }else {
            System.out.println("not prime no: "+n);
        }
    }
    public static void primeBetween(int a,int b){
        while(a<=b) {
            int count = 0;
            for (int i = 2; i <= a / 2; i++) {
                if(a%i==0){
                    count++;
                }
            }
            if(count==0){
                System.out.print(a+":,");
            }else{
                count=0;
            }
            a++;
        }
    }
public static void primeArray(int[] arr){

        for(int i=0;i<arr.length;i++){
            int count=0;
            for(int j=2;j<=arr[i]/2;j++){
                if(arr[i]%j==0){
                    count++;
                }
            }
            if(count==0){
                System.out.print("["+arr[i]+"]");
            }else{
                count=0;
            }
        }
}

    public static void main(String [] args) throws Exception
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no.");
        int n=sc.nextInt();
        //prim(n);
        //int m=sc.nextInt();
        //primeBetween(n,m);
        int[] arr=new int[n];
        System.out.println("Entre the element: ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        primeArray(arr);
    }
}
