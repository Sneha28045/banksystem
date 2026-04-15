import java.util.Scanner;

// ELC - Execution Logic Class
public class BankELC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initial User Input
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter your address: ");
        String address = sc.nextLine();
        
        System.out.print("Enter your phone number: ");
        long phone = sc.nextLong();
        
        System.out.print("Enter your initial deposit balance: ");
        double initialBalance = sc.nextDouble();

        // Create Object
        BankApplication account = new BankApplication(name, address, phone, initialBalance);

        int choice = 0;
        while (choice != 4) {
            System.out.println("\n**** Select an Option from Below ****");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Show Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your option [1-4]: ");
            
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.print("Enter your withdrawal amount: ");
                        double wAmt = sc.nextDouble();
                        account.withdraw(wAmt);
                        break;
                    case 2:
                        System.out.print("Enter deposit money: ");
                        double dAmt = sc.nextDouble();
                        account.deposit(dAmt);
                        break;
                    case 3:
                        account.showBalance();
                        break;
                    case 4:
                        System.out.println("Thank You!");
                        break;
                    default:
                        System.out.println("Invalid option");
                }
            } else {
                System.out.println("Invalid option");
                sc.next(); // Clear invalid input
            }
        }
        sc.close();
    }
}
