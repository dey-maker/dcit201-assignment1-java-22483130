 //David Ackom Hayford | 22483130 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        System.out.println("=== Q1: MoMoWallet Test ===");

        // Create two valid wallets
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        // 1. Valid and invalid deposit
        System.out.println("Valid deposit (6000): " + ama.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.0));

        // 2. Withdrawal with wrong PIN
        System.out.println("Withdraw wrong PIN: " + ama.withdraw(100.0, "9999"));

        // 3. Successful withdrawal
        System.out.println("Valid withdraw (1500): " + ama.withdraw(1500.0, "1234"));

        // 4. Transfer between wallets
        System.out.println("Transfer to Kwame (500): " + ama.transfer(kwame, 500.0, "1234"));

        // 5. Withdrawal larger than balance (Ama has 4000 left)
        System.out.println("Withdraw > balance (4500): " + ama.withdraw(4500.0, "1234"));

        // 6. Withdrawal breaking daily limit (1500 + 500 = 2000 already withdrawn; +3500 = 5500 > 5000)
        System.out.println("Withdraw > daily limit (3500): " + ama.withdraw(3500.0, "1234"));

        // 7. PIN change
        System.out.println("Change PIN (wrong old): " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN (valid): " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw with new PIN (200): " + ama.withdraw(200.0, "5678"));

        // 8. Invalid phone number caught
        try {
            MoMoWallet badWallet = new MoMoWallet("Kofi", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        // 9. Print both wallets at the end
        System.out.println("\nFinal Wallet States:");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kwame + " | Transactions: " + kwame.getTransactionCount());
    }
}
