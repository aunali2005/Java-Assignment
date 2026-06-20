/* Write a Java program to print the first n terms of the 
Fibonacci series*/
import java.util.Scanner;
public class Fibo{
 public static void main(String[] args){
Scanner sc = new Scanner(System.in);
        System.out.println("ENTER num: ");
        System.out.print("Enter the number of terms: ");
        int n = sc.nextInt();

        int first = 0, second = 1;

        System.out.println("Fibonacci Series up to " + n + " terms:");

        for (int i = 1; i <= n; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }

        sc.close();
        
         
 }
}