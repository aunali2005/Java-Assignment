import java.util.Scanner;

public class IsSorted {
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

      System.out.print( " Enter size of an array:- ");
    int n = sc.nextInt();
    int[] arr = new int[5];
     System.out.print( " Enter Elements of an array:- ");
      for(int i=0;i<n;i++){
     arr[i]=sc.nextInt();
      }
      int c=0;
      for(int i=0;i<n;++i){
        if(arr[i]>arr[(i+1)%n]) c++;
      }
      if(c<=1) System.out.println("True");
      else System.out.println("False");
      sc.close();
    }
}
