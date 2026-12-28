public class CardPayment extends PaymentMethod {
    private final String cardLast4;
    private final double limit;
    public CardPayment(String accountHolder, double balance, String cardLast4, double limit) {
        super(accountHolder, balance);
        this.cardLast4 = cardLast4;
        this.limit = limit;
    }
    @Override
    public boolean processPayment(double amount) {
        if (amount > limit) {
            System.out.printf("Card ****%s declined (limit %.2f).%n", cardLast4, limit);
            return false;
        }
        return super.processPayment(amount);
    }
}
