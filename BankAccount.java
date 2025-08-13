public class BankAccount {
    private String accountHolder;
    private String accountNumber;
    private double balance;

    public BankAccount(String accountHolder, String accountNumber, double balance){
        this.accountHolder=accountHolder;
        this.accountNumber=accountNumber;
        this.balance=balance;

    }

    public void deposit (double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("SUCCESSFULLY DEPOSITED");
        }else{
            System.out.println("INVALID AMOUNT");
        }
    }
    public void withdraw(double amount){
        if(amount>0 && amount<balance){
            balance-=amount;
            System.out.println("SUCCESSFULLY WITHDRAW");
        }else if(amount>balance){
            System.out.println("INSUFFICIENT BALANCE");
        }else{
            System.out.println("INVALID AMOUNT");
        }
    }
    public void showbalance(){
        System.out.println("The balance is : Rs. " + balance + "/-");
    }
    public void alldetails(){
        System.out.println("All details are listed below:-");
        System.out.println("AccountHolder Name: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance is: Rs." + balance +"/-");
    }
}
