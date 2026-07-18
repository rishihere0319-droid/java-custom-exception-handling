// Custom exception for insufficient balance
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// Custom exception for invalid deposit amount
class InvalidDepositException extends Exception {
    public InvalidDepositException(String message) {
        super(message);
    }
}

// BankAccount class
class BankAccount {
    private double balance;

    public BankAccount(final double initialBalance) {
        // Using a ternary operator for a cleaner look
        this.balance = (initialBalance < 0) ? 0 : initialBalance;
    }

    // Method to deposit money
    public void deposit(final double amount) throws InvalidDepositException {
        if (amount <= 0) {
            throw new InvalidDepositException("Deposit amount must be greater than zero.");
        }
        this.balance += amount;
        System.out.printf("Successfully deposited: %.1f%n", amount);
    }

    // Method to withdraw money
    public void withdraw(final double amount) throws InsufficientBalanceException {
        if (amount > this.balance) {
            throw new InsufficientBalanceException("Insufficient balance for withdrawal.");
        }
        this.balance -= amount;
        System.out.printf("Successfully withdrawn: %.1f%n", amount);
    }

    // Method to display balance
    public void displayBalance() {
        System.out.printf("Current balance: %.1f%n", this.balance);
    }
}

// Main class to test the program
public class UserDefinedExceptionDemo {
    public static void main(String[] args) {
        final BankAccount account = new BankAccount(5000); // Initial balance

        // First transaction block
        try {
            account.displayBalance();
            account.deposit(2000);  // Valid deposit
            account.withdraw(8000); // Invalid withdrawal (should throw exception)
        } catch (InvalidDepositException e) {
            System.out.println("Deposit Error: " + e.getMessage());
        } catch (InsufficientBalanceException e) {
            System.out.println("Withdrawal Error: " + e.getMessage());
        }

        // Second transaction block
        try {
            account.deposit(-500);  // Invalid deposit (should throw exception)
        } catch (InvalidDepositException e) {
            System.out.println("Deposit Error: " + e.getMessage());
        }

        account.displayBalance();
    }
}