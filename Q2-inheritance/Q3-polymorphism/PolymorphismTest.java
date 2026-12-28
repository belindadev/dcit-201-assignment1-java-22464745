public class PolymorphismTest {
    public static void main(String[] args) {
        PaymentMethod[] methods = {
            new MoMoPayment("Belinda Avorgbedor", 500.00, "0241234567", "MTN"),
            new CardPayment("Belinda Avorgbedor", 1200.00, "4821", 600.00),
            new BankTransferPayment("Belinda Avorgbedor", 2000.00, "GCB Bank", 15.00)
        };

        double[] charges = {150.00, 750.00, 400.00};

        for (int i = 0; i < methods.length; i++) {
            methods[i].processPayment(charges[i]);
        }
    }
}
