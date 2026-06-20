/*Write a program to search an element in array.*/

import java.util.Arrays;
import java.util.Scanner;
public class SearchEle {

      public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

      System.out.print( " Enter size of an array:- ");
    int n = sc.nextInt();
    int[] arr = new int[5];
     System.out.print( " Enter Elements of an array:- ");
    for(int i=0;i<n;i++){
     arr[i]=sc.nextInt();
     }
     System.out.print( " Enter target:-");
     int tar =sc.nextInt();
     int i=0,j=n-1;
     boolean b=false;
Arrays.sort(arr);
     while(i<j){
     int mid=i+(j-i)/2;
     if(arr[mid]==tar) {
      b=true;
      break;}
     else if(arr[mid]>tar) j=mid-1;
     else 
       i=mid+1;
     }
     if(b) 
       System.out.println("Found");
    else 
    System.out.println("NOT FOUND");
     
    sc.close(); 
    
}
}