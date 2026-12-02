public class BasicMembership extends Membership {
    BasicMembership(String n) {
        super(n, 1);
    }

    BasicMembership(String n, int x) {
        super(n, x);
    }

    protected double monthlyFee() {
        return 1000.0;
    }

    String type() {
        return "BASIC";
    }

    double totalFee() {
        return monthlyFee() * noOfMonths;
    }

    String receipt() {
        return this.ID + " " + this.name + " " + this.type() + " " + this.noOfMonths + " Month(s) Rs."
                + String.format("%.2f", totalFee());
    }
}
