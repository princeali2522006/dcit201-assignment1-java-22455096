
/*
 * Name: Ahmed Sabit Ali
 * Student ID: 22455096
 * Question: 1 - Encapsulation
 */

public class MoMoWallet {

    // Private fields
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    // Daily withdrawal limit
    public static final double DAILY_LIMIT = 5000.0;

    // Constructor
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("Invalid PIN");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    // Deposit money into the wallet
    public boolean deposit(double amount) {

        if (amount <= 0) {
            return false; // Invalid deposit amount
        }
        balance += amount;
        transactionCount++;
        return true;

    }

    // Withdraw money from the wallet
    public boolean withdraw(double amount, String pin) {

        // Check 1: Verify PIN
        if (!this.pin.equals(pin)) {
            return false;
        }

        // Check 2: Amount must be positive
        if (amount <= 0) {
            return false;
        }

        // Check 3: Sufficient balance
        if (amount > balance) {
            return false;
        }

        // Check 4: Daily withdrawal limit
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        // Check 5: Update wallet
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }

    // Transfer money to another wallet
    public boolean transfer(MoMoWallet to, double amount, String pin) {

        if (to == null || to == this) {
            return false;
        }

        if (this.withdraw(amount, pin)) {
            if (to.deposit(amount)) {
                return true;
            }

            // Refund if deposit fails
            this.balance += amount;
            this.withdrawnToday -= amount;
            this.transactionCount--;
        }

        return false;
    }

    // Change wallet PIN
    public boolean changePin(String oldPin, String newPin) {

        if (!this.pin.equals(oldPin)) {
            return false;
        }

        if (newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }

        this.pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" +
                phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }

}
