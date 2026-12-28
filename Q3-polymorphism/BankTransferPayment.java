public class BankTransferPayment extends PaymentMethod {
    private final String bankName;
    private final double fee;
    public BankTransferPayment(String accountHolder, double balance, String bankName, double fee) {
        super(accountHolder, balance);
        this.bankName = bankName;
        this.fee = Math.max(0.0, fee);
    }
    @Override
    public boolean processPayment(double amount) {
        double total = amount + fee;
        if (amount <= 0 || total > balance) {
            System.out.printf("Transfer rejected (%s).%n", bankName);
            return false;
        }
        balance -= total;
        System.out.printf("Bank transfer GHS %.2f via %s. Balance: GHS %.2f%n", amount, bankName, balance);
        return true;
    }
}
