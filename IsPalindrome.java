/* Write a Java program to check whether a number is a 
palindrome */
import java.util.Scanner;

public class IsPalindrome{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

             System.out.print( " Enter number ");
        
        int n = sc.nextInt();
     int temp=n;
        int rev=0;
        while(temp>0){
            rev=rev*10+(temp%10);
            temp/=10;

        }
        if(n==rev)
             System.out.print("Palindrome ");
        else 
        System.out.print("Not A Palindrome ");
        sc.close();
        }
}
