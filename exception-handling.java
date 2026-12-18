import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

/**
 * Topic 6: Exception Handling (Checked/Unchecked, Custom Exceptions, try-with-resources).
 */
class ExceptionHandling {
    static class InsufficientFundsException extends Exception {
        public InsufficientFundsException(String message) {
            super(message);
        }
    }

    static void processWithdrawal(double balance, double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Requested " + amount + " exceeds balance " + balance);
        }
        System.out.println("Withdrew " + amount + ", remaining: " + (balance - amount));
    }

    public static void main(String[] args) {
        try {
            processWithdrawal(2500, 1000);
            processWithdrawal(1500, 3000);
        } catch (InsufficientFundsException e) {
            System.out.println("Business error caught: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        } finally {
            System.out.println("Transaction audit completed.");
        }

        // try-with-resources automatically closes AutoCloseable resources
        try (BufferedReader reader = new BufferedReader(new StringReader("Line 1\nLine 2"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("Read: " + line);
            }
        } catch (IOException e) {
            System.out.println("I/O error: " + e.getMessage());
        }
    }
}
