public class BankAccount extends BaseAccount {
    private final double flatFee;

    public BankAccount(String holder, double balance, double flatFee) {
        super(holder, balance);
        this.flatFee = Math.max(0.0, flatFee);
    }

    @Override
    protected double feeFor(double amount) {
        return flatFee;
    }
}
