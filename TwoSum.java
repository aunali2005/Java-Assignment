import java.util.Scanner;

public class TwoSum {
      public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

    System.out.print( " Enter size of an array:- ");
    int n = sc.nextInt();
    int[] nums = new int[5];
     System.out.print( " Enter Elements of an array:- ");
    for(int i=0;i<n;i++){
     nums[i]=sc.nextInt();
     }
     System.out.print( " Enter Target:- ");
     int tar = sc.nextInt();
     for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (nums[i] + nums[j] == tar) {
                    System.out.println(i+" "+ j);
                }
            }
        }
        sc.close();
       
    }
}

