package JustWain.Task3;

import java.util.Scanner;

public class Main {
    static final String MENU = """
            ------------------
            Выберите действие:
            1. Информация о программе.
            2. Информация о разработчике.
            3. Посчитать период колебаний.
            4. Демонстрация (массив, toString, equals, hashCode).
            5. Выход.
            ------------------""";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println(MENU);
            int choice = (int) readDouble(scanner);

            switch (choice) {
                case 1 -> System.out.println("Программа считает период колебаний математического и пружинного маятников.");
                case 2 -> System.out.println("Разработчик: Багриновский Георгий Олегович РИ-250911");
                case 3 -> handleCalculation(scanner);
                case 4 -> demo();
                case 5 -> { return; }
                default -> System.out.println("Некорректный ввод. Повторите попытку.");
            }
        }
    }

    static void handleCalculation(Scanner scanner) {
        System.out.println("Тип маятника: 1 - математический, 2 - пружинный");
        int type = (int) readDouble(scanner);

        try {
            Oscillator oscillator;
            if (type == 1) {
                System.out.println("Введите длину нити l (м):");
                double l = readDouble(scanner);
                System.out.println("Введите ускорение свободного падения g (м/с^2):");
                double g = readDouble(scanner);
                oscillator = new MathematicalPendulum("Математический маятник", l, g);
            } else if (type == 2) {
                System.out.println("Введите массу m (кг):");
                double m = readDouble(scanner);
                System.out.println("Введите жёсткость k (Н/м):");
                double k = readDouble(scanner);
                oscillator = new SpringPendulum("Пружинный маятник", m, k);
            } else {
                System.out.println("Некорректный ввод. Повторите попытку.");
                return;
            }
            System.out.printf("Период колебаний T (с): %.2f%n", oscillator.calculatePeriod());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    static void demo() {
        Oscillator[] items = {
                new MathematicalPendulum("Маятник на Земле", 1.0, 9.81),
                new SpringPendulum("Пружина", 0.5, 20),
                new MathematicalPendulum("Маятник на Луне", 1.0, 1.62)
        };

        System.out.println("- Полиморфная обработка массива:");
        for (Oscillator o : items) {
            System.out.println(o + " -> T = " + String.format("%.2f", o.calculatePeriod()));
        }

        System.out.println("- equals и hashCode:");
        Oscillator a = new MathematicalPendulum("Маятник", 1.0, 9.81);
        Oscillator b = new MathematicalPendulum("Маятник", 1.0, 9.81);
        Oscillator c = new MathematicalPendulum("Маятник", 2.0, 9.81);
        Oscillator d = new SpringPendulum("Маятник", 1.0, 9.81);

        System.out.println("a.equals(b) = " + a.equals(b));
        System.out.println("a.equals(c) = " + a.equals(c));
        System.out.println("a.equals(d) = " + a.equals(d) + " (разные классы)");
        System.out.println("a.hashCode() = " + a.hashCode());
        System.out.println("b.hashCode() = " + b.hashCode());
        System.out.println("c.hashCode() = " + c.hashCode());

        System.out.println("- Проверка параметров:");
        try {
            new SpringPendulum("Ошибка", -1, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    static double readDouble(Scanner scanner) {
        while (true) {
            try {
                return scanner.nextDouble();
            } catch (Exception e) {
                System.out.println("Некорректный ввод. Повторите попытку.");
                scanner.next();
            }
        }
    }
}