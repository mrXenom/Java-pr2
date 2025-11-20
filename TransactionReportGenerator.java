package org.example;
import java.util.List;
public class TransactionReportGenerator {

    public void printBalanceReport(double totalBalance) {
        System.out.println("Загальний баланс: " + totalBalance);
    }

    public void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }
    public void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("10 найбільших витрат:");
        for (Transaction expense : topExpenses) {
            System.out.println(expense.getDescription() + ": " + expense.getAmount());
        }
    }
    public void printHighestAndLowestExpensesReport(String startDate, String endDate, TransactionAnalyzer.ExpenseResult result) {
        System.out.println("\nНайменша витрата:");
        Transaction highest = result.getHighest();
        System.out.println("  Дата: " + highest.getDate());
        System.out.println("  Сума: " + highest.getAmount());
        System.out.println("  Категорія: " + highest.getDescription());

        System.out.println("\nНайбільша витрата:");
        Transaction lowest = result.getLowest();
        System.out.println("  Дата: " + lowest.getDate());
        System.out.println("  Сума: " + lowest.getAmount());
        System.out.println("  Категорія: " + lowest.getDescription());
    }
}

