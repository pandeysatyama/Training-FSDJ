interface client {
    void displayAccountDetails();
    void deposit(double amount);
    void withdraw(double amount);
}

class BankAccount implements client {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    public BankAccount(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: $" + balance);
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: $" + amount);
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }
}

public classes Test {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("123456", "Raja Sharma", 1000.0);
        account1.displayAccountDetails();
        account1.deposit(500.0);
        account1.withdraw(200.0);
        account1.displayAccountDetails();
    }
}