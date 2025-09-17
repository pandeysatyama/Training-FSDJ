public class EncapsulationDemo {
    public static void main(String[] args) {

        System.out.println("=== ENCAPSULATION DEMONSTRATION ===");

        BankAccount account1 = new BankAccount("ACC12345", "Ram Sharma", 1000.0, "Savings", true, 1234);
        BankAccount account2 = new BankAccount("ACC12346", "Shyam Sharma", 2000.0, "Current", true, 5678);

        account1.printDetails();
        account2.printDetails();
    }
}
class BankAccount {
    private String accountnumber;
    private String accountHolderName;
    private double balance;
    private String accountType;
    private boolean isActive;
    private int pin;

    public BankAccount(String accountnumber, String accountHolderName, double balance, String accountType, boolean isActive, int pin) {

        if (accountnumber == null || accountnumber.length() < 8) {
            throw new IllegalArgumentException("Account number must be at least 8 characters long.");
        }

        if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        }

        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        if (pin < 1000 || pin > 9999) {
            throw new IllegalArgumentException("PIN must be a 4-digit number.");
        }
        this.accountnumber = accountnumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.accountType = accountType;
        this.isActive = isActive;
        this.pin = pin;
    }

    public void printDetails() {
        System.out.println("Account Number: " + accountnumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
        System.out.println("Account Type: " + accountType);
        System.out.println("Active: " + isActive);
        System.out.println("PIN: " + pin);
        System.out.println("---------------------------");
    }
}


