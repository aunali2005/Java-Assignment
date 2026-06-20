import java.util.Scanner;

public class RotatedArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

      System.out.print( " Enter size of an array:- ");
    int n = sc.nextInt();
    int[] arr = new int[5];
     System.out.print( " Enter Elements of an array:- ");
      for(int i=0;i<n;i++){
     arr[i]=sc.nextInt();
      }
       System.out.print( " Enter Targeted Elements of an array:- ");
       int tar=sc.nextInt();
       int l=0,h=n-1;
       while(l<=h){
        int m =l+ (h-l)/2;
        if(arr[m]==tar) {System.out.println("Found at" + m ); return;}
        if(arr[m]>=arr[l]){
            if(arr[l]<=tar && arr[m]>tar) h=m-1;
            else l=m+1;
        }
        else{
             
            if(arr[m]<tar && arr[h]>=tar) l=m+1;
            else h=m-1;
        }
        }
        System.out.println("Cannot Find");
       }
    }

