package JustWain.Task1;

public class Triangle {
    private static final double EPS = 1e-9;

    private final double x1, y1;
    private final double x2, y2;
    private final double x3, y3;

    public Triangle(double x1, double y1,
                    double x2, double y2,
                    double x3, double y3) {
        this.x1 = x1; this.y1 = y1;
        this.x2 = x2; this.y2 = y2;
        this.x3 = x3; this.y3 = y3;

        if (samePoint(x1, y1, x2, y2)
                || samePoint(x2, y2, x3, y3)
                || samePoint(x1, y1, x3, y3)) {
            throw new IllegalArgumentException("Вырожденный треугольник");
        }

        if (Math.abs(doubleSignedArea()) < EPS) {
            throw new IllegalArgumentException("Вырожденный треугольник");
        }
    }

    private static boolean samePoint(double x1, double y1, double x2, double y2) {
        return Math.abs(x1 - x2) < EPS && Math.abs(y1 - y2) < EPS;
    }

    private double doubleSignedArea() {
        return (x2 - x1) * (y3 - y1) - (x3 - x1) * (y2 - y1);
    }

    private static double distance(double x1, double y1, double x2, double y2) {
        return Math.hypot(x2 - x1, y2 - y1);
    }

    public double sideAB() { return distance(x1, y1, x2, y2); }
    public double sideBC() { return distance(x2, y2, x3, y3); }
    public double sideCA() { return distance(x3, y3, x1, y1); }

    public double perimeter() {
        return sideAB() + sideBC() + sideCA();
    }

    public double area() {
        return Math.abs(doubleSignedArea()) / 2.0;
    }

    @Override
    public String toString() {
        return String.format("Triangle[(%.2f; %.2f), (%.2f; %.2f), (%.2f; %.2f)]",
                x1, y1, x2, y2, x3, y3);
    }
}