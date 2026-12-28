public class BankTransferPayment extends PaymentMethod {
    private final String bankName;
    private final double flatFee;

    public BankTransferPayment(String accountHolder, double balance, String bankName, double flatFee) {
        super(accountHolder, balance);
        this.bankName = bankName;
        this.flatFee = Math.max(0.0, flatFee);
    }

    @Override
    public boolean processPayment(double amount) {
        double total = amount + flatFee;

        if (amount <= 0) {
            System.out.println("Transfer rejected: amount must be positive.");
            return false;
        }
        if (total > balance) {
            System.out.printf("Transfer rejected (%s): need GHS %.2f incl. GHS %.2f fee, have GHS %.2f%n",
                    bankName, total, flatFee, balance);
            return false;
        }

        balance -= total;
        System.out.printf("Bank transfer GHS %.2f (+%.2f fee) via %s. Balance: GHS %.2f%n",
                amount, flatFee, bankName, balance);
        return true;
    }
}
