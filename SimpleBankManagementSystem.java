import java.util.Scanner;
public class SimpleBankManagementSystem {
     double balance;
    void deposit(double amount){
        balance+=amount;
        System.out.println("Amount Deposited Successfully");

    }
    void withdraw(double amount){
        if(balance>=amount){
            balance-=amount;
        }
        else{
            System.out.println("Insufficient Amount");
        }
    }
    public void displayBalance(){
         System.out.println("Balance"+balance);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SimpleBankManagementSystem account1 = new SimpleBankManagementSystem();
        System.out.println("1. Deposit Amount");
        System.out.println("2. Withdraw Amount");
        System.out.println("3.Display balance");
         System.out.println("4. Exit");

        System.out.println("Enter Choice");
        int choice = sc.nextInt();
        while(true){
        switch(choice){
            case 1 -> {
                System.out.println("Enter Amount");
                double amount = sc.nextDouble();
                account1.deposit(amount);
                account1.displayBalance();
                return;
                }
            case 2 -> {
                System.out.println("Enter Amount");
                double amount1 = sc.nextDouble();
                account1.withdraw(amount1);
                return;
                }
            case 3-> {
                 account1.displayBalance();
                 return;

            }
             case 4 -> {
                    System.out.println("Thank You!");
                    sc.close();
                    return;
                }
                 
            default -> System.out.println("Invalid choice");

                    }      
                      }
                     
        
    }
   

    
}
