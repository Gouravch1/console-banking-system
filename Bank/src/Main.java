import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankService service = new BankService();
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Show All Accounts");
            System.out.println("6. Exit");
            System.out.println("Choose Your Input -> ");

            int choice = sc.nextInt();
            sc.nextLine();
            try{
                switch (choice){
                    case 1 -> {
                        System.out.println("Enter Your Name : ");
                        String name = sc.nextLine();
                        System.out.println("Enter Account Num : ");
                        long accNum = sc.nextLong();
                        System.out.println("Enter Amount to Deposit : ");
                        double amount = sc.nextDouble();
                        service.createAccount(name , accNum , amount);
                    }
                    case 2 -> {
                        System.out.println("Enter Account Num : ");
                        long accNum = sc.nextLong();
                        System.out.println("Enter Amount to Deposit : ");
                        double amount = sc.nextDouble();
                        service.deposit(accNum , amount);
                    }
                    case 3 -> {
                        System.out.println("Enter Account Num : ");
                        long accNum = sc.nextLong();
                        System.out.println("Enter Amount to Withdraw : ");
                        double amount = sc.nextDouble();
                        service.withdraw(accNum , amount);
                    }
                    case 4 ->{
                        System.out.println("Enter Account Num : ");
                        long accNum = sc.nextLong();
                        BankAccount acc = service.findAccount(accNum);
                        System.out.println(acc.getBalance());
                    }
                    case 5 ->{
                        service.showAll();
                    }
                    case 6 ->{
                        System.out.println("GoodBye see you soon !");
                        sc.close();
                        return;
                    }
                    default -> System.out.println("Invalid Choice");
                }
            } catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }


    }
}