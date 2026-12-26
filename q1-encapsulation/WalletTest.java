// Name: Bess Kuukua Aseda Bassaw | ID: 22485193 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet aj = new MoMoWallet("Aj Shabeel", "0241234567", "1234");
        MoMoWallet linds = new MoMoWallet("Lindsay Straube", "0209876543", "5678");

        System.out.println("Valid deposit: " + aj.deposit(1000));
        System.out.println("Invalid deposit: " + aj.deposit(-50));
        System.out.println("Wrong PIN: " + aj.withdraw(100, "0000"));
        System.out.println("Good withdrawal: " + aj.withdraw(200, "1234"));
        System.out.println("Zero withdrawal: " + aj.withdraw(0, "1234"));
        System.out.println("Transfer: " + aj.transfer(linds, 100, "1234"));
        System.out.println("Transfer to null: " + aj.transfer(null, 50, "1234"));
        System.out.println("Transfer to self: " + aj.transfer(aj, 50, "1234"));
        System.out.println("More than balance: " + aj.withdraw(3000, "1234"));

        aj.deposit(6000);
        System.out.println("Over daily limit: " + aj.withdraw(4800, "1234"));

        System.out.println("Change PIN, wrong old PIN: " + aj.changePin("0000", "4321"));
        System.out.println("Change PIN, bad new PIN: " + aj.changePin("1234", "12"));
        System.out.println("Change PIN: " + aj.changePin("1234", "4321"));
        System.out.println("Old PIN after change: " + aj.withdraw(10, "1234"));
        System.out.println("New PIN after change: " + aj.withdraw(10, "4321"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad PIN", "0241234567", "12ab");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("Phone: " + aj.getPhoneNumber() + ", owner: " + aj.getOwnerName());
        System.out.println("Aj balance: " + aj.getBalance());
        System.out.println("Aj transactions: " + aj.getTransactionCount());
        System.out.println("Lindsay transactions: " + linds.getTransactionCount());
        System.out.println(aj);
        System.out.println(linds);
    }
}
