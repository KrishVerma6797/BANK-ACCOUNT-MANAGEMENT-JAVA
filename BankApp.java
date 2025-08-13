import java.util.Scanner;
public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER ACCOUNT HOLDER NAME: ");
        String name= sc.nextLine();

        System.out.println("ENTER ACCOUNT NUMBER: ");
        String accno=sc.nextLine();

        System.out.println("ENTER INITIAL BALANCE");
        double balance=sc.nextDouble();

        BankAccount ba=new BankAccount(name, accno, balance);

        BankService bs= new BankService(ba);
        bs.start();

        sc.close();
    }  
}
