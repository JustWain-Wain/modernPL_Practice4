package JustWain.Task2;

import java.util.Objects;

public class CreditAccount extends Account {
    private final double creditLimit;
    private final double annualRate;

    public CreditAccount(int id, String owner, double balance, double creditLimit, double annualRate) {
        super(id, owner, balance);
        this.creditLimit = creditLimit;
        this.annualRate = annualRate;
    }

    public double getCreditLimit() { return creditLimit; }
    public double getAnnualRate() { return annualRate; }

    @Override
    protected double getMinBalance() {
        return -creditLimit;
    }

    @Override
    public void monthlyUpdate() {
        if (getBalance() < 0) {
            updateBalance(getBalance() * annualRate / 12);
        }
    }

    @Override
    public String getDescription() {
        return super.getDescription() + String.format(
                " [Кредитный, лимит: %.2f, ставка по долгу: %.1f%% годовых]", creditLimit, annualRate * 100);
    }

    @Override
    public String toString() {
        return super.toString() + "{creditLimit=" + creditLimit + ", annualRate=" + annualRate + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        CreditAccount other = (CreditAccount) o;
        return Double.compare(creditLimit, other.creditLimit) == 0
                && Double.compare(annualRate, other.annualRate) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), creditLimit, annualRate);
    }
}