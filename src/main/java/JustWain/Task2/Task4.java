package JustWain.Task2;

public class Task4 {
    public static void main(String[] args) {
        Account[] accounts = {
                new BankAccount(1001, "Иван Петров", 5000, 50),
                new BankAccount(1002, "Мария Ким", 12000, 75),
                new SavingsAccount(2001, "Анна Смирнова", 20000, 0.06),
                new SavingsAccount(2002, "Павел Орлов", 8000, 0.05),
                new CreditAccount(3001, "Олег Волков", -3000, 10000, 0.24),
                new CreditAccount(3002, "Елена Белова", 500, 5000, 0.20)
        };

        double totalBefore = 0;   // сумма балансов до обновления
        double totalAfter = 0;    // сумма балансов после обновления
        double totalFunds = 0;    // сумма положительных балансов после обновления
        double totalDebt = 0;     // сумма долгов после обновления

        for (Account acc : accounts) {
            totalBefore += acc.getBalance();

            System.out.println(acc.getDescription());
            acc.monthlyUpdate();

            System.out.println("  После обновления: " + acc);
            System.out.println();

            double b = acc.getBalance();
            totalAfter += b;
            if (b >= 0) {
                totalFunds += b;
            } else {
                totalDebt += -b;
            }
        }

        System.out.println("Итоги по банку:");
        System.out.printf("Суммарный баланс до обновления:    %.2f%n", totalBefore);
        System.out.printf("Суммарный баланс после обновления: %.2f%n", totalAfter);
        System.out.printf("Изменение за месяц:                %.2f%n", totalAfter - totalBefore);
        System.out.printf("Средства на счетах:                %.2f%n", totalFunds);
        System.out.printf("Общий долг:                        %.2f%n", totalDebt);
    }
}