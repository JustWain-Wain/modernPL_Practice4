package JustWain.Task3;

public abstract class Oscillator {
    private final String name;

    protected Oscillator(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название не может быть пустым.");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double calculatePeriod();

    protected static double requirePositive(double value, String title) {
        if (!(value > 0) || Double.isInfinite(value)) {
            throw new IllegalArgumentException(title + " должно быть положительным числом.");
        }
        return value;
    }

    @Override
    public String toString() {
        return String.format("%s{name='%s', T=%.2f с}", getClass().getSimpleName(), name, calculatePeriod());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return name.equals(((Oscillator) o).name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}