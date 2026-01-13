package Test1;

import java.util.Scanner;

public class Lcm {

    public static int lc(int a,int b){
        if(b==0){
            return a;
        }
        return lc(b, a%b);
    }
    public static int lcmNo(int[] arr){
        int lcm=arr[0];
        for(int i=1;i<arr.length;i++){
            int curnumber=arr[i];
            lcm=(lcm*curnumber)/ lc(lcm,curnumber);
        }
        return lcm;
    }
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the size of array");
    int n=sc.nextInt();
    System.out.println("Enter the element");
    int[] arr=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    int result=lcmNo(arr);
    System.out.println(result);
}
}
