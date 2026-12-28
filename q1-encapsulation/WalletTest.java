// 22460118 Agyeman Randolph Kwesi
// Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(6000));
        System.out.println("Invalid deposit: " + ama.deposit(-50));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(100, "0000"));
        System.out.println("Good withdrawal: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer to Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("More than balance: " + ama.withdraw(10000, "1234"));
        System.out.println("Over daily limit: " + ama.withdraw(4500, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));

        try {
            MoMoWallet bad = new MoMoWallet("Test", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught error: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);
    }
}