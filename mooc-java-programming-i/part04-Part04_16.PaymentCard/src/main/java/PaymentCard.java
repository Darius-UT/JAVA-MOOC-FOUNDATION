public class PaymentCard {
    private double balance;

    public PaymentCard(double openingBalance) {
        if (openingBalance < 0) {
            return;
        }
        this.balance = openingBalance;
    }

    @Override 
    public String toString() {
        return "The card has a balance of " + this.balance + " euros";
    }

    public void eatAffordably() {
        final double threshold = 2.6;

        if (this.balance < threshold) {
            return;
        }

        this.balance -= threshold;
    }

    public void eatHeartily() {
        final double threshold = 4.6;

        if (this.balance < threshold) {
            return;
        }

        this.balance -= threshold;
    }

    public void addMoney(double amount) {
        if (amount < 0) {
            return;
        }
        
        double expectedBalance = this.balance + amount;

        this.balance = (expectedBalance > 150) ? 150 : expectedBalance;
    }
}