import java.util.Scanner;

class Reverse {
    public static  int reverse(int x) {
        int temp=x,rev=0;

        while(temp!=0){
            if(rev>Integer.MAX_VALUE/10 || rev<Integer.MIN_VALUE/10) return 0;
            int rem = temp%10;
            rev = rev*10+rem;
            temp/=10;
        }
        return rev;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter num");
        int x = sc.nextInt();
        System.out.println("REVERSE NUM"+reverse(x));
        sc.close();
    }
}