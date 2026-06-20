import java.util.*;


class Codechef
{
	public static void main (String[] args) 
	{
            try ( // your code goes here
                    Scanner sc = new Scanner(System.in)) {
                System.out.print( " Enter No. of testcases ");
                int t=sc.nextInt();
                while(t-->0){
                    System.out.print( " Enter First height ");
                    int x=sc.nextInt();
                    System.out.print( " Enter Second height ");
                    int y =sc.nextInt();
                    if(x>y)System.out.println('A');
                    else System.out.println('B');
                }
            }

	}
   
}
