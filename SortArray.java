import java.util.Arrays;
import java.util.Scanner;

public class SortArray {
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

      System.out.print( " Enter size of an array:- ");
    int n = sc.nextInt();
    int[] arr = new int[5];
     System.out.print( " Enter Elements of an array:- ");
    for(int i=0;i<n;i++){
     arr[i]=sc.nextInt();
     }
     Arrays.sort(arr);
     for(int i=0;i<n;i++){
      System.out.print(arr[i]+ " ");
     }
    

}
}
