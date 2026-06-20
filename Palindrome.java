/*Write a Java Program to Print all palindrome numbers 
between 1 and 1000p */
public class Palindrome {
    public static  boolean  Ispalindrome(int n){
        int temp=n;
        int rev=0;
        while(temp>0){
            rev=rev*10+(temp%10);
            temp/=10;

        }
        if(rev==n) 
        return true;
        else
         return false;
    }
    public static void main(String[] args){
        for(int i=1;i<=1000;i++){
        if(Ispalindrome(i))
             System.out.print(i+ " ");
        }
    }

}
