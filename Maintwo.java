import java.util.*;
public class Maintwo {
    public static void main(String[] args) {
        atmm();
    }
    public static void atmm(){
        int choice;
        int balance =0;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("===== ATM Menu =====");
            System.out.println("1. Deposit\n" +
                    "2. Withdraw\n" +
                    "3. Check Balance\n" +
                    "4. Exit");
            System.out.print("enter your choice : ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit : ");
                    int deposit = sc.nextInt();
                    balance += deposit;
                    System.out.println("ammount deposited !");
                    System.out.println("current balance " + balance);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw : ");
                    int withdraw = sc.nextInt();
                    if (withdraw > balance) {
                        System.out.println("Balance low !...");
                    } else {
                        balance -= withdraw;
                        System.out.println("amount withdrawn : " + withdraw);
                        System.out.println("your current balance : " + balance);
                    }
                    break;
                case 3:
                    System.out.println("Your current balance : " + balance);
                    break;
                case 4:
                    System.out.println("thank you for using this bank");
                    break;
                default:
                    System.out.print("enter correct option.. try again");
            }

        } while (choice != 4);
    }
}