import java.util.Scanner;

public class SecondLargestnum {
    //Write a program to find second largest element in array.
      public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

      System.out.print( " Enter size of an array:- ");
    int n = sc.nextInt();
    int[] arr = new int[n];
     System.out.print( " Enter Elements of an array:- ");
    for(int i=0;i<n;i++)
     arr[i]=sc.nextInt();
    int largest = Integer.MIN_VALUE;
int secondLargest = Integer.MIN_VALUE;

for (int num : arr) {
    if (num > largest) {
        secondLargest = largest;
        largest = num;
    } else if (num > secondLargest && num < largest) {
        secondLargest = num;
    }
}
    }
}
