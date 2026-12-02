public class PremiumMembership extends Membership implements Freezable {
    protected int freezeDays = 0;
    PremiumMembership(String n, int x) {
        super(n, x);
    }

    PremiumMembership(String n) {
        super(n, 1);
    }

    protected double monthlyFee() {
        return 2500.0;
    }

    String type() {
        return "PREMIUM";
    }

    double totalFee() {
        double fees = super.totalFee();
        if (this.noOfMonths >= 6) {
            fees = fees - (fees * 0.1);
        }
        return fees;
    }

    String receipt() {
        return this.ID + " " + this.name + " " + this.type() + " " + this.noOfMonths + " Month(s) Rs."
                + String.format("%.2f", totalFee());
    }
}
