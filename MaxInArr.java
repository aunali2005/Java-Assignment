import java.util.Scanner;

public class MaxInArr {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

      System.out.print( " Enter size of an array:- ");
    int n = sc.nextInt();
    int[] arr = new int[5];
     System.out.print( " Enter Elements of an array:- ");
    int  ma=Integer.MIN_VALUE;
      for(int i=0;i<n;i++){
     arr[i]=sc.nextInt();
     ma=Math.max(arr[i], ma);
      }
       System.out.print( " MAX Elements of an array:- "+ma);
      sc.close();
    }
}
