package JustWain.Task1;

public class Main {
    public static void main(String[] args) {
        Triangle[] triangles = {
                new Triangle(0, 0, 4, 0, 0, 3),        // прямоугольный 3-4-5
                new Triangle(0, 0, 2, 0, 1, Math.sqrt(3)), // равносторонний
                new Triangle(-1, -1, 3, 2, 5, -4)      // произвольный
        };

        for (Triangle t : triangles) {
            System.out.println(t);
            System.out.printf("  AB = %.4f, BC = %.4f, CA = %.4f%n",
                    t.sideAB(), t.sideBC(), t.sideCA());
            System.out.printf("  Периметр = %.4f%n", t.perimeter());
            System.out.printf("  Площадь  = %.4f%n%n", t.area());
        }

        double[][] bad = {
                {0, 0, 1, 1, 2, 2},   // три точки на одной прямой
                {1, 1, 1, 1, 5, 7},   // две вершины совпадают
                {3, 3, 3, 3, 3, 3}    // все вершины совпадают
        };

        for (double[] c : bad) {
            try {
                new Triangle(c[0], c[1], c[2], c[3], c[4], c[5]);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}
