package Test1;

import java.util.Scanner;

public class CountVa {
    public static void countval( String str, int ind,int[] count){
        if(ind==str.length()){
            return;
        }
        char ch =Character.toLowerCase(str.charAt(ind));
        if(Character.isLetter(ch)){
            if("aeiou".indexOf(ch)!=-1){
                count[0]++;
            }
            else{
                count[1]++;
            }
        }
        countval(str,ind +1,count);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String");
        String str=sc.nextLine();
        int[] count=new int[2];
        countval(str,0,count);
        System.out.println("Vowels :"+ count[0]);
        System.out.println("consonents :" + count[1]);

    }

}
