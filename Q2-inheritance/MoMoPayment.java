public class MoMoPayment extends PaymentMethod {
    private final String phoneNumber;
    private final String network; // e.g., MTN, Telecel, AT

    public MoMoPayment(String accountHolder, double balance, String phoneNumber, String network) {
        super(accountHolder, balance);
        this.phoneNumber = phoneNumber;
        this.network = network;
    }

    @Override
    public boolean processPayment(double amount) {
        double fee = amount * 0.01; // 1% MoMo transfer fee example
        double total = amount + fee;

        if (amount <= 0) {
            System.out.println("MoMo rejected: amount must be positive.");
            return false;
        }
        if (total > balance) {
            System.out.printf("MoMo rejected (%s %s): need GHS %.2f incl. fee, have GHS %.2f%n",
                    network, phoneNumber, total, balance);
            return false;
        }

        balance -= total;
        System.out.printf("MoMo paid GHS %.2f (+%.2f fee) via %s (%s). Balance: GHS %.2f%n",
                amount, fee, network, phoneNumber, balance);
        return true;
    }
}
