public class MoMoPayment extends PaymentMethod {
    private final String phoneNumber, network;
    public MoMoPayment(String accountHolder, double balance, String phoneNumber, String network) {
        super(accountHolder, balance);
        this.phoneNumber = phoneNumber;
        this.network = network;
    }
    @Override
    public boolean processPayment(double amount) {
        double total = amount * 1.01;
        if (amount <= 0 || total > balance) {
            System.out.printf("MoMo rejected (%s %s).%n", network, phoneNumber);
            return false;
        }
        balance -= total;
        System.out.printf("MoMo paid GHS %.2f via %s (%s). Balance: GHS %.2f%n", amount, network, phoneNumber, balance);
        return true;
    }
}
