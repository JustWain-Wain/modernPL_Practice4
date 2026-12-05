package JustWain.Task2;

import java.util.Objects;

public class BankAccount extends Account {
    private final double monthlyFee;

    public BankAccount(int id, String owner, double balance, double monthlyFee) {
        super(id, owner, balance);
        this.monthlyFee = monthlyFee;
    }

    public double getMonthlyFee() { return monthlyFee; }

    @Override
    public void monthlyUpdate() {
        updateBalance(-monthlyFee);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + String.format(" [Расчётный, плата за обслуживание: %.2f/мес]", monthlyFee);
    }

    @Override
    public String toString() {
        return super.toString() + "{monthlyFee=" + monthlyFee + "}";
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o) && Double.compare(monthlyFee, ((BankAccount) o).monthlyFee) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), monthlyFee);
    }
}