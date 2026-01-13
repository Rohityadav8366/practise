package LeetCode;

import java.util.Scanner;

public class CountSub {
    public static int countSubarray(int[] num,int k){
        int count=0;
        
        return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int[] num=new int[n];
        for(int i=0;i<n;i++){
            num[i]= sc.nextInt();
        }
        System.out.println(countSubarray(num,k));
    }
}
