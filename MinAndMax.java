import java.util.Scanner;

public class MinAndMax {
       public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

      System.out.print( " Enter size of an array:- ");
    int n = sc.nextInt();
    int[] arr = new int[5];
     System.out.print( " Enter Elements of an array:- ");
     int mini=Integer.MAX_VALUE;
     int maxi = Integer.MIN_VALUE;
    for(int i=0;i<n;i++){
     arr[i]=sc.nextInt();
     mini=Math.min(mini,arr[i]);
    maxi=Math.max(maxi,arr[i]);
}
System.out.println("Maximum:"+maxi);
System.out.println("Minimum:"+mini);

}
}
