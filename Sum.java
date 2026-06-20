import java.util.Scanner;

public class Sum {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    System.out.print( " Enter number ");
        
    int n = sc.nextInt();
     int temp=n;
    int sum=0;
    while(temp>0){
        sum+=(temp%10);
        temp/=10;

        }
     System.out.println("SUM OF DIGITS "+ sum);
     sc.close();
    }
}
