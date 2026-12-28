// David Ackom Hayford | 22483130 | Question 1
public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

  
    
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("^0\\d{9}$")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        }
        if (pin == null || !pin.matches("^\\d{4}$")) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    // 3. Deposit: rejects 0 or negative numbers
    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        this.balance += amount;
        this.transactionCount++;
        return true;
    }

    // 4. Withdraw: checks PIN, positive amount, sufficient balance, and daily limit
    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false;
        }
        if (amount <= 0 || amount > this.balance) {
            return false;
        }
        if (this.withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        this.balance -= amount;
        this.withdrawnToday += amount;
        this.transactionCount++;
        return true;
    }

    // 5. Transfer: reuses withdraw() on sender and deposit() on receiver
    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false; // Reject null receiver or sending money to yourself
        }
        if (this.withdraw(amount, pin)) {
            to.deposit(amount);
            return true;
        }
        return false;
    }

    // 6. Change PIN: requires old PIN match + valid 4-digit new PIN
    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin)) {
            return false;
        }
        if (newPin == null || !newPin.matches("^\\d{4}$")) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    // 8. Getters only (strictly NO setBalance() and NO getPin())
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
        // e.g., "0241234567" -> "024" + "****" + "567"
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    // 9. Formatted summary string
    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}


