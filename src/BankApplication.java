// BLC - Business Logic Class
class BankApplication {
    String customerName;
    String customerAddress;
    long phoneNumber;
    double balance;

    // Parameterized Constructor
    public BankApplication(String customerName, String customerAddress, long phoneNumber, double balance) {
        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.phoneNumber = phoneNumber;
        this.balance = balance;
        System.out.println("Account Created Successfully!");
    }

    // Method 1: Deposit
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount. Amount must be positive.");
        } else {
            balance += amount;
            System.out.println("Deposit success, available balance: " + balance);
        }
    }

    // Method 2: Withdraw
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > balance) {
            System.out.println("Insufficient funds");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful, remaining balance: " + balance);
        }
    }

    // Method 3: Show Balance
    public void showBalance() {
        System.out.println("Your balance is " + balance);
    }
}

