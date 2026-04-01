public class BankAccount {
    private String accountHolder;
    private long accountNumber;
    private double balance;

    public BankAccount(String accountHolder , long accountNumber , double balance){
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    //getters
    public String getAccountHolder() {return accountHolder;}
    public long getAccountNumber(){return accountNumber;}
    public double getBalance(){return balance;}

    //deposit
    public void deposit(double amount){
        if(amount <= 0) throw new IllegalArgumentException("Amount must be positive");
            this.balance += amount;
            System.out.println("Amount deposited your current balance is : " + getBalance());

    }

    //withdraw
    public void withdraw(double amount){
        if(amount <= 0) throw new IllegalArgumentException("Amount must be greater than zero");
        if(amount > getBalance()) throw new IllegalArgumentException("Insufficient balance");
            this.balance -= amount;
            System.out.println("Amount withdrawn your current balance is : " + getBalance());
    }

    //Display
    @Override
    public String toString(){
        return "Account[" + accountNumber + "] | " +  accountHolder + " | Balance: ₹" + balance;
    }

}
