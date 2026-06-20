import java.util.Scanner;

class Retrieve{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
         System.out.println("Enter Size");
            int N = sc.nextInt();

            long[] B = new long[N];
            long sumB = 0;
             System.out.println("Enter Elements: ");

            for (int i = 0; i < N; i++) {
                B[i] = sc.nextLong();
                sumB += B[i];
            }

            long S = sumB / (N + 1);

            for (int i = 0; i < N; i++) {
                System.out.print(B[i] - S);

                if (i < N - 1)
                    System.out.print(" ");
            }
            System.out.println();
        

        sc.close();
    }
}