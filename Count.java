import java.util.Scanner;

public class Count {
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

             System.out.print( " Enter number ");
        
        int temp = sc.nextInt();
     
        int c=0;
        while(temp>0){
    
            c++;
            temp/=10;

        }
        System.out.println("Total digits " + c);
    }
}
