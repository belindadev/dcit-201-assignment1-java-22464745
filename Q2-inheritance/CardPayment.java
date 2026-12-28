public class CardPayment extends PaymentMethod {
    private final String cardLast4;
    private final double perTransactionLimit;

    public CardPayment(String accountHolder, double balance, String cardLast4, double perTransactionLimit) {
        super(accountHolder, balance);
        this.cardLast4 = cardLast4;
        this.perTransactionLimit = perTransactionLimit;
    }

    @Override
    public boolean processPayment(double amount) {
        if (amount > perTransactionLimit) {
            System.out.printf("Card ****%s declined: GHS %.2f exceeds limit of GHS %.2f%n",
                    cardLast4, amount, perTransactionLimit);
            return false;
        }
        return super.processPayment(amount);
    }
}
