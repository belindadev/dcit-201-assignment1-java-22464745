public class InheritanceTest {
    public static void main(String[] args) {
        MoMoPayment momo = new MoMoPayment("Belinda Avorgbedor", 500.00, "0241234567", "MTN");
        CardPayment card = new CardPayment("Belinda Avorgbedor", 1200.00, "4821", 600.00);

        momo.processPayment(150.00);
        momo.processPayment(900.00); // should fail (balance + fee)

        card.processPayment(750.00); // should fail (limit)
        card.processPayment(300.00); // should succeed
    }
}
