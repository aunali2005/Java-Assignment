import java.util.Scanner;

class Pow {
    public static double myPow(double x, int n) {
        if(n==0) return 1.0;
        long N=n;
        if(n==1) return x;
        if(n==-1) return 1/x;
        if(n<0){
            N=-N;
            x=1/x;
        }
        double pow=1;
        while(N>0){
           if((N & 1) ==1 )
            pow*=x;
            x*=x;
            N=N>>1;

        }
        return pow;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter num");
        double n = sc.nextDouble();
         System.out.println("Enter power");
        int p = sc.nextInt();
        System.out.println(myPow(n,p));
        sc.close();

    }
}
