import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    System.out.print( " Enter number ");
        
    int n = sc.nextInt();
    int temp=n;
    int arm = 0;

    while(temp>0){
        int rem = temp%10;
        arm+=(rem*rem*rem);
        temp/=10;
        }
    if(n==arm) System.out.println("Armstrong");
        else 
        System.out.println(" Not An Armstrong");
        
}
}