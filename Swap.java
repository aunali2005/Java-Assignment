// Write a Java program to swap two numbers using a  temporary variable
import java.util.Scanner;
public class Swap{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER !ST NUM: ");
        int num1 = sc.nextInt();
         System.out.println("ENTER 2nd NUM: ");
        int num2 = sc.nextInt();
         System.out.println("before Swap "+ "num1 "+ num1 +" num2  "+ num2);
        int temp=num1;
        num1=num2;
        num2=temp;
        System.out.println("After Swap "+ "num1 "+ num1 +" num2"+ num2);


    }
}