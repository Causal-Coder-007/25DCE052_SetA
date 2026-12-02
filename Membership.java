
abstract class Membership {
    final protected String ID;
    final protected String name;
    int noOfMonths;
    public static int counter = 0;

    Membership(String n) {
        name = n;
        noOfMonths = 1;
        counter++;
        ID = "FC00" + counter;
    }

    Membership(String n, int x) {
        name = n;
        if (x >= 1 && x <= 24) {
            noOfMonths = x;
            counter++;
            ID = "FC00" + counter;
        } else {
            throw new InvalidDurationException("Rejected: Invalid duration: "+x +" (allowed 1 to 24)");
        }
    }

    abstract String type();

    protected abstract double monthlyFee();

    double totalFee() {
        return monthlyFee() * noOfMonths;
    }

    abstract String receipt();

   static int getCreated() {
        return counter;
    }
    String getName(){
        return this.name;
    }
}