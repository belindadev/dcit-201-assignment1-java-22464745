public class AbstractionTest {
    public static void main(String[] args) {
        Payable[] accounts = {
            new WalletAccount("Belinda Avorgbedor", 500.00),
            new BankAccount("Belinda Avorgbedor", 1500.00, 12.50)
        };
        double[] amounts = {200.00, 600.00};
        for (int i = 0; i < accounts.length; i++) {
            accounts[i].pay(amounts[i]);
        }
    }
}
