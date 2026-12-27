// Oduro Benedicta Asumaa | 22448981 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Ofori", "0557654321", "4321");

        System.out.println("Valid deposit: " + ama.deposit(1500.0));
        System.out.println("Invalid deposit: " + ama.deposit(0));
        System.out.println("Wrong-PIN withdrawal: " + ama.withdraw(200.0, "9999"));
        System.out.println("Successful withdrawal: " + ama.withdraw(300.0, "1234"));
        System.out.println("Successful transfer: " + ama.transfer(kwame, 400.0, "1234"));
        System.out.println("Amount larger than balance: " + kwame.withdraw(5000.0, "4321"));
        ama.deposit(5000.0);
        System.out.println("Withdrawal breaks daily limit: " + ama.withdraw(4800.0, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "5678"));

        try {
            new MoMoWallet("Bad Phone", "123456789", "1234");
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid phone caught: " + error.getMessage());
        }

        System.out.println(ama);
        System.out.println(kwame);
    }
}
