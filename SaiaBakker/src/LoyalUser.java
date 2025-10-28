public class LoyalUser extends User{
    private double cashback;

    public double getCashback() {
        return cashback;
    }

    public void setCashback(double cashback) {
        this.cashback = cashback;
    }

    @Override
    public double sum(double a, double b) {
        double sum;

        sum = a*b;
        setCashback(sum*0.5);
        return sum;
    }
}
