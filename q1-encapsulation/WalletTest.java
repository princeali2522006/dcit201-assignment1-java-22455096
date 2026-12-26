
/*
 * Name: Ahmed Sabit Ali
 * Student ID: 22455096
 * Question: 1 - Encapsulation
 */

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet(
                "Ali", "0241234567", "1234");

        MoMoWallet wallet2 = new MoMoWallet(
                "John", "0551234567", "5678");

        // Test 1: Valid deposit
        System.out.println("Valid deposit: "
                + wallet1.deposit(2000));

        // Test 2: Invalid deposit
        System.out.println("Invalid deposit: "
                + wallet1.deposit(-100));

        // Test 3: Withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: "
                + wallet1.withdraw(200, "9999"));

        // Test 4: Successful withdrawal
        System.out.println("Successful withdrawal: "
                + wallet1.withdraw(500, "1234"));

        // Test 5: Transfer between wallets
        System.out.println("Transfer: "
                + wallet1.transfer(wallet2, 300, "1234"));

        // Test 6: Withdrawal exceeding balance
        System.out.println("Insufficient balance: "
                + wallet1.withdraw(5000, "1234"));

        // Add more money to ensure sufficient balance
        wallet1.deposit(5000);

        // Test 7: Withdrawal exceeding daily limit
        System.out.println("Daily limit exceeded: "
                + wallet1.withdraw(4500, "1234"));

        // Test 8: Change PIN
        System.out.println("Change PIN: "
                + wallet1.changePin("1234", "4321"));

        // Test 9: Invalid phone number
        try {
            MoMoWallet invalidWallet = new MoMoWallet("Test", "12345", "1111");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: "
                    + e.getMessage());
        }

        // Print both wallets
        System.out.println("\nFinal Wallet Details:");
        System.out.println(wallet1);
        System.out.println(wallet2);
        System.out.println("Ali's transactions: " + wallet1.getTransactionCount());
        System.out.println("John's transactions: " + wallet2.getTransactionCount());
    }
}
