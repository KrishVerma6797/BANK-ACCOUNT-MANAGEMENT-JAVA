import java.util.Scanner;
public class BankService {
    private BankAccount account;
    private Scanner sc;

    public BankService(BankAccount account){
        this.account=account;
        this.sc= new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Account Details");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

        int choice=sc.nextInt();

        switch (choice){
            case 1:
                System.out.println("Enter the money to be deposited: ");
                account.deposit(sc.nextDouble());
                break;

            case 2:
                System.out.println("Enter the amount to be withdraw");
                account.withdraw(sc.nextDouble());
                break;

            case 3:
                account.showbalance();
                break;

            case 4: 
                account.alldetails();
                break;

            case 5:
                System.out.println("Thank You for banking with us.");
                break;

            default:
                System.out.println("Inavalid Option Chosen");

            }
        }
    }
}
