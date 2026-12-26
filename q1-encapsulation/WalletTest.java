// Okantey Naa Okailey 22488471 Question 1: Encapsulation
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet naa = new MoMoWallet("Naa Okailey", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Mensah", "0209876543", "4321");

        // Valid and invalid deposit
        System.out.println("Valid deposit (6000): " + naa.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + naa.deposit(-50.0));
        System.out.println("Invalid deposit (0): " + naa.deposit(0.0));

        //  Withdrawal with wrong PIN
        System.out.println("Withdraw wrong PIN: " + naa.withdraw(200.0, "9999"));

        //  Successful withdrawal
        System.out.println("Withdraw valid (500): " + naa.withdraw(500.0, "1234"));

        //  Transfer between wallets
        System.out.println("Transfer Naa -> Kofi (1200): " + naa.transfer(kofi, 1200.0, "1234"));

        //  Withdrawal larger than balance
        System.out.println("Withdraw > balance: " + naa.withdraw(99999.0, "1234"));

        //  Withdrawal that breaks daily limit
        // Naa already withdrew 500 + 1200 = 1700 today; 3400 would bring it to 5100 (> 5000)
        System.out.println("Withdraw breaks daily limit (3400): " + naa.withdraw(3400.0, "1234"));

        // 7. PIN change
        System.out.println("Change PIN (valid): " + naa.changePin("1234", "5678"));
        System.out.println("Change PIN (bad new PIN): " + naa.changePin("5678", "12a4"));

        // 8. Invalid phone number caught
        try {
            new MoMoWallet("Kojo", "1234567890", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        // Final wallet states
        System.out.println("\n--- Final Wallets ---");
        System.out.println(naa + " | Txns: " + naa.getTransactionCount());
        System.out.println(kofi + " | Txns: " + kofi.getTransactionCount());
    }
}