package org.example;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

class TransactionAnalyzerTest {
    @Test
    public void testCalculateTotalBalance() {
        Transaction transaction1 = new Transaction("2023-01-01", 100.0, "Дохід");
        Transaction transaction2 = new Transaction("2023-01-02", -50.0, "Витрата");
        Transaction transaction3 = new Transaction("2023-01-03", 150.0, "Дохід");
        List<Transaction> transactions = Arrays.asList(transaction1, transaction2, transaction3);
        TransactionAnalyzer analyzer = new TransactionAnalyzer(transactions);
        double result = analyzer.calculateTotalBalance();
        Assertions.assertEquals(200.0, result, "Розрахунок загального балансу неправильний");
    }
    @Test
    public void testCountTransactionsByMonth() {
        // Підготовка тестових даних
        Transaction transaction1 = new Transaction("01-02-2023", 50.0, "Дохід");
        Transaction transaction2 = new Transaction("15-02-2023", -20.0, "Витрата");
        Transaction transaction3 = new Transaction("05-03-2023", 100.0, "Дохід");
        List<Transaction> transactions = Arrays.asList(transaction1, transaction2, transaction3);

        // Створення екземпляру TransactionAnalyzer з тестовими даними
        TransactionAnalyzer analyzer = new TransactionAnalyzer(transactions);

        int countFeb = analyzer.countTransactionsByMonth("02-2023");
        int countMar = analyzer.countTransactionsByMonth("03-2023");

        // Перевірка результатів
        Assertions.assertEquals(2, countFeb, "Кількість транзакцій за лютий неправильна");
        Assertions.assertEquals(1, countMar, "Кількість транзакцій за березень неправильна");
    }
    @Test
    public void testTopExpenses(){
        List<Transaction> transactions = Arrays.asList(
         new Transaction("01-02-2023", 50.0, "Дохід"),
         new Transaction("15-02-2023", -20.0, "Витрата"),
         new Transaction("03-02-2023", -15.5, "Витрата"),
         new Transaction("05-02-2023", 1200.0, "Дохід"),
         new Transaction("07-02-2023", -45.8, "Витрата"),
         new Transaction("10-02-2023", -32.9, "Витрата"),
         new Transaction("12-02-2023", 300.0, "Дохід"),
         new Transaction("14-02-2023", -25.0, "Витрата"),
         new Transaction("18-02-2023", -89.99, "Витрата"),
         new Transaction("20-02-2023", 150.0, "Дохід"),
         new Transaction("22-02-2023", -60.4, "Витрата"),
        new Transaction("25-02-2023", -15.0, "Витрата"),
        new Transaction("28-02-2023", 450.0, "Дохід"),
         new Transaction("01-03-2023", -120.0, "Витрата"),
         new Transaction("03-03-2023", -75.3, "Витрата"),
        new Transaction("05-03-2023", 200.0, "Дохід"),
        new Transaction("08-03-2023", -50.0, "Витрата"),
        new Transaction("10-03-2023", -35.7, "Витрата")
    );
        TransactionAnalyzer analyzer = new TransactionAnalyzer(transactions);
        List<Transaction> smallestTransactions = Arrays.asList(
                new Transaction("01-03-2023", -120.0, "Витрата"),
                new Transaction("18-02-2023", -89.99, "Витрата"),
                new Transaction("03-03-2023", -75.3, "Витрата"),
                new Transaction("22-02-2023", -60.4, "Витрата"),
                new Transaction("08-03-2023", -50.0, "Витрата"),
                new Transaction("07-02-2023", -45.8, "Витрата"),
                new Transaction("10-03-2023", -35.7, "Витрата"),
                new Transaction("10-02-2023", -32.9, "Витрата"),
                new Transaction("14-02-2023", -25.0, "Витрата"),
                new Transaction("15-02-2023", -20.0, "Витрата")
        );
        List<Transaction> result = analyzer.findTopExpenses();
        Assertions.assertEquals(smallestTransactions, result, "Значення неправильні");
    }
}
