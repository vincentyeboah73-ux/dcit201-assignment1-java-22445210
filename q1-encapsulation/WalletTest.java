// Name: Yeboah Vincent | ID: 22445210 | Question: 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet w1 = new MoMoWallet("Yeboah Vincent", "0549781833", "1234");
        MoMoWallet w2 = new MoMoWallet("Ama Mensah", "0241234567", "4321");

        System.out.println("Valid deposit (6000.0): " + w1.deposit(6000.0));
        System.out.println("Invalid deposit (-50.0): " + w1.deposit(-50.0));
        System.out.println("Withdraw wrong PIN: " + w1.withdraw(200.0, "9999"));
        System.out.println("Withdraw valid (500.0): " + w1.withdraw(500.0, "1234"));
        System.out.println("Transfer to w2 (300.0): " + w1.transfer(w2, 300.0, "1234"));
        System.out.println("Withdraw over balance (9000.0): " + w1.withdraw(9000.0, "1234"));
        System.out.println("Withdraw over daily limit (4500.0): " + w1.withdraw(4500.0, "1234"));
        System.out.println("Change PIN valid: " + w1.changePin("1234", "5678"));

        try {
            new MoMoWallet("Test User", "1234567890", "1111");
            System.out.println("Invalid phone check: FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println("Final w1: " + w1);
        System.out.println("Final w2: " + w2);
    }
}