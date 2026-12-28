public class WalletAccount extends BaseAccount {
    public WalletAccount(String holder, double balance) {
        super(holder, balance);
    }

    @Override
    protected double feeFor(double amount) {
        return amount * 0.01;
    }
}
