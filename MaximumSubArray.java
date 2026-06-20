import java.util.Scanner;

public class MaximumSubArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

      System.out.print( " Enter size of an array:- ");
    int n = sc.nextInt();
    int[] arr = new int[5];
     System.out.print( " Enter Elements of an array:- ");
      for(int i=0;i<n;i++){
     arr[i]=sc.nextInt();
      }
      int cs=arr[0];
      int ms = arr[0];
      for(int i=0;i<n;i++){
        cs=Math.max(cs,cs+arr[i]);
        ms=Math.max(cs,ms);
      }
      System.out.println("Maximum sum of subarray is: " + ms);


      
    }
}
