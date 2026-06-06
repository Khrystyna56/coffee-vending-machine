public class PaymentProcessor {
    private double balance;

    public PaymentProcessor() {
        this.balance = 0.0;
    }

    public boolean authorizeCard(double amount) {
        System.out.println("Card authorized for: $" + amount);
        this.balance += amount;
        return true;
    }

    public double handleCash(double inserted, double price) {
        if (inserted >= price) {
            this.balance += price;
            double change = inserted - price;
            return change;
        }
        return -1.0;
    }

    public void resetBalance() {
        this.balance = 0.0;
    }
}