import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Transaction {
    private LocalDateTime timestamp;
    private String type;
    private BigDecimal amount;
    private BigDecimal balanceAfter;

    public Transaction(LocalDateTime timestamp, String type, BigDecimal amount, BigDecimal balanceAfter) {
        this.timestamp = timestamp;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public BigDecimal getBalanceAfter() {
        return balanceAfter;
    }
}

public class BankAccMan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Setup initial variables
        BigDecimal balance = new BigDecimal("10000.00"); // Starting balance in DKK
        List<Transaction> transactions = new ArrayList<>();

        System.out.println("=== Bank Account System ===");
        System.out.println("Starting balance: " + balance + " DKK");

        // 2. Main program loop
        while (true) {
            System.out.println("\nChoose an action: (d) Deposit, (w) Withdraw, (q) Quit");
            System.out.print("Your choice: ");
            String choice = scanner.nextLine().trim().toLowerCase();

            if (choice.equals("q")) {
                System.out.println("\nExiting system. Goodbye!");
                break;
            } else if (choice.equals("d")) {
                System.out.print("Enter deposit amount (DKK): ");
                try {
                    BigDecimal depositAmount = new BigDecimal(scanner.nextLine());
                    if (depositAmount.compareTo(BigDecimal.ZERO) > 0) {
                        balance = balance.add(depositAmount);

                        transactions.add(new Transaction(
                                LocalDateTime.now(),
                                "Deposit",
                                depositAmount,
                                balance
                        ));

                        System.out.println("Deposited " + depositAmount + " DKK. New balance: " + balance + " DKK");
                    } else {
                        System.out.println("Invalid amount.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid amount.");
                }
            } else if (choice.equals("w")) {
                System.out.print("Enter withdrawal amount (DKK): ");
                try {
                    BigDecimal withdrawAmount = new BigDecimal(scanner.nextLine());
                    if (withdrawAmount.compareTo(BigDecimal.ZERO) > 0) {
                        if (withdrawAmount.compareTo(balance) <= 0) {
                            balance = balance.subtract(withdrawAmount);

                            transactions.add(new Transaction(
                                    LocalDateTime.now(),
                                    "Withdrawal",
                                    withdrawAmount,
                                    balance
                            ));

                            System.out.println("Withdrew " + withdrawAmount + " DKK. New balance: " + balance + " DKK");
                        } else {
                            System.out.println("Insufficient funds.");
                        }
                    } else {
                        System.out.println("Invalid amount.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid amount.");
                }
            } else {
                System.out.println("Invalid choice. Please enter 'd', 'w', or 'q'.");
            }

            // 3. Display transaction history
            System.out.println("\n--- Transaction History ---");
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            for (Transaction t : transactions) {
                System.out.println(t.getTimestamp().format(formatter) + " | " +
                        t.getType() + " | " +
                        t.getAmount() + " DKK | Balance after: " +
                        t.getBalanceAfter() + " DKK");
            }
        }

        scanner.close();
    }
}
