import java.util.*;

public class ATM {
    static int balance = 10000;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Deposit\n2.Withdraw\n3.Check Balance\n4.Exit");
            System.out.print("Choose: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter amount: ");
                    int d = sc.nextInt();
                    balance += d;
                    System.out.println("Deposited Successfully");
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    int w = sc.nextInt();
                    if (w <= balance) {
                        balance -= w;
                        System.out.println("Withdraw Successful");
                    } else {
                        System.out.println("Insufficient Balance");
                    }
                    break;

                case 3:
                    System.out.println("Balance = " + balance);
                    break;

                case 4:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid Option");
            }
        }
    }
}