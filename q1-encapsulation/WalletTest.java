// Name: Elizabeth Dogbey | Student ID: 22457097 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(8000));
        System.out.println("Deposit of 0: " + ama.deposit(0));
        System.out.println("Kofi deposit: " + kofi.deposit(100));
        System.out.println("Wrong PIN: " + ama.withdraw(200, "0000"));
        System.out.println("Negative withdrawal: " + ama.withdraw(-5, "1234"));
        System.out.println("Successful withdrawal: " + ama.withdraw(200, "1234"));
        System.out.println("Transfer to Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to self: " + ama.transfer(ama, 50, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 50, "1234"));
        System.out.println("More than balance: " + ama.withdraw(10000, "1234"));
        System.out.println("Over daily limit: " + ama.withdraw(4600, "1234"));
        System.out.println("Wrong old PIN: " + ama.changePin("0000", "4321"));
        System.out.println("Bad new PIN: " + ama.changePin("1234", "12"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));
        System.out.println("Ama's transactions: " + ama.getTransactionCount());

        try {
            new MoMoWallet("Bad Phone", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad PIN", "0241111111", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);
    }
}