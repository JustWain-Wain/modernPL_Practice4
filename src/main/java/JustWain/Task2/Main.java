package JustWain.Task2;

public class Main {
    public static void main(String[] args) {
        Account a1 = new BankAccount(1001, "Иван Петров", 5000, 50);
        Account a2 = new SavingsAccount(1002, "Анна Смирнова", 20000, 0.06);
        Account a3 = new CreditAccount(1003, "Олег Волков", 1000, 10000, 0.24);

        Account[] accounts = {a1, a2, a3};

        System.out.println("- Описание счетов:");
        for (Account acc : accounts) {
            System.out.println(acc.getDescription());
        }

        System.out.println("\n- Операции:");
        System.out.println("Снятие 8000 с кредитного: " + a3.withdraw(8000));
        System.out.println("Снятие 6000 с расчётного: " + a1.withdraw(6000));
        a1.deposit(1000);

        System.out.println("\n- Ежемесячное обновление:");
        for (Account acc : accounts) {
            acc.monthlyUpdate();
            System.out.println(acc.getDescription());
        }

        System.out.println("\n- toString / equals / hashCode:");
        System.out.println(a1);
        Account copy = new BankAccount(1001, "Иван Петров", 0, 50);
        System.out.println("a1.equals(copy): " + a1.equals(copy));
        System.out.println("hashCode равны: " + (a1.hashCode() == copy.hashCode()));
        System.out.println("a1.equals(a2): " + a1.equals(a2));
    }
}