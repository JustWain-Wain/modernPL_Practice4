package JustWain.Task2;

import java.util.Objects;

public class SavingsAccount extends Account {
    private final double annualRate;

    public SavingsAccount(int id, String owner, double balance, double annualRate) {
        super(id, owner, balance);
        this.annualRate = annualRate;
    }

    public double getAnnualRate() { return annualRate; }

    @Override
    public void monthlyUpdate() {
        updateBalance(getBalance() * annualRate / 12);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + String.format(" [Накопительный, ставка: %.1f%% годовых]", annualRate * 100);
    }

    @Override
    public String toString() {
        return super.toString() + "{annualRate=" + annualRate + "}";
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o) && Double.compare(annualRate, ((SavingsAccount) o).annualRate) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), annualRate);
    }
}