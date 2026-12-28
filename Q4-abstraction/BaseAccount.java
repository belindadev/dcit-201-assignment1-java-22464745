public abstract class BaseAccount implements Payable {
    protected final String holder;
    protected double balance;

    protected BaseAccount(String holder, double balance) {
        this.holder = holder;
        this.balance = Math.max(0.0, balance);
    }

    @Override
    public double getBalance() {
        return balance;
    }

    protected abstract double feeFor(double amount);

    @Override
    public boolean pay(double amount) {
        if (amount <= 0) {
            System.out.println("Rejected for " + holder + ": amount must be positive.");
            return false;
        }
        double total = amount + feeFor(amount);
        if (total > balance) {
            System.out.printf("Rejected for %s: need GHS %.2f, have GHS %.2f%n", holder, total, balance);
            return false;
        }
        balance -= total;
        System.out.printf("Paid GHS %.2f (%s). Balance: GHS %.2f%n", amount, holder, balance);
        return true;
    }
}
