public class PaymentMethod {
    protected String accountHolder;
    protected double balance;
    public PaymentMethod(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = Math.max(0.0, balance);
    }
    public double getBalance() { return balance; }
    public boolean processPayment(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Payment rejected for " + accountHolder + ".");
            return false;
        }
        balance -= amount;
        System.out.printf("Paid GHS %.2f (%s). Balance: GHS %.2f%n", amount, accountHolder, balance);
        return true;
    }
}
