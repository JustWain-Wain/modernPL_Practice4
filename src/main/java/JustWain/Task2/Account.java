package JustWain.Task2;

import java.util.Objects;

public class Account {
    private final int id;
    private String owner;
    private double balance;

    public Account(int id, String owner, double balance) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;
    }

    public int getId() { return id; }
    public String getOwner() { return owner; }
    public double getBalance() { return balance; }

    public void setOwner(String owner) { this.owner = owner; }
    public void setBalance(double balance) { this.balance = balance; }

    public void updateBalance(double delta) {
        balance += delta;
    }

    protected double getMinBalance() {
        return 0;
    }

     public void deposit(double amount) throws IllegalArgumentException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма пополнения должна быть положительной");
        }
        updateBalance(amount);
    }

    public boolean withdraw(double amount) throws IllegalArgumentException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма снятия должна быть положительной");
        }
        if (balance - amount < getMinBalance()) {
            return false;
        }
        updateBalance(-amount);
        return true;
    }

    public void monthlyUpdate() { }

    public String getDescription() {
        return String.format("Счёт №%d, владелец: %s, баланс: %.2f", id, owner, balance);
    }

    @Override
    public String toString() {
        return getDescription();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Account other = (Account) o;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}