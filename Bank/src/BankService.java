import java.util.ArrayList;
import java.util.List;

public class BankService{
    private List<BankAccount> accounts = new ArrayList<>();
    // New Account creation
    public void createAccount(String name , long accNum , double amount){
        for(BankAccount acc : accounts){
            if(acc.getAccountNumber() == accNum){
                throw new IllegalArgumentException("Account already exists");
            }
        }
        accounts.add(new BankAccount(name , accNum , amount));
        System.out.println("Congrats your account is created");
    }
    //find accounts
    public BankAccount findAccount(long accNum){
        for(BankAccount acc : accounts){
            if(acc.getAccountNumber() == accNum){
               return acc;
            }
        }
        throw new IllegalArgumentException("Account not found");
    }
    // withdraw amount
    public void withdraw(long accNum , double amount)
    {
        BankAccount acc = findAccount(accNum);
        acc.withdraw(amount);
    }
    // deposit amount
    public void deposit(long accNum , double amount)
    {
        BankAccount acc = findAccount(accNum);
        acc.deposit(amount);
    }
    // show all accounts
    public void showAll(){
        for(BankAccount acc : accounts){
            System.out.println(acc.toString());
        }
    }
}
