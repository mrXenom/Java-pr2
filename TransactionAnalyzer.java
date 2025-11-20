package org.example;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Comparator;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

public class TransactionAnalyzer {
    private final List<Transaction> transactions;
    private DateTimeFormatter dateFormatter;


    public TransactionAnalyzer(List<Transaction> transactions) {
        this.transactions = transactions;
        this.dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    }

    // Метод для розрахунку загального балансу
    public double calculateTotalBalance() {
        double balance = 0;
        for (Transaction transaction : transactions) {
            balance += transaction.getAmount();
        }
        return balance;
    }
    public int countTransactionsByMonth(String monthYear) {
        int count = 0;
        for (Transaction transaction : transactions) {
            LocalDate date = LocalDate.parse(transaction.getDate(), dateFormatter);
            String transactionMonthYear = date.format(DateTimeFormatter.ofPattern("MM-yyyy"));
            if (transactionMonthYear.equals(monthYear)) {
                count++;
            }
        }
        return count;
    }
    public List<Transaction> findTopExpenses() {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0) // Вибірка лише витрат (від'ємні значення)
                .sorted(Comparator.comparing(Transaction::getAmount)) // Сортування за сумою
                .limit(10) // Обмеження результату першими 10 записами
                .collect(Collectors.toList()); // Збір результату в список
    }
    public ExpenseResult findHighestAndLowestExpenses(String startDate, String endDate) {
        LocalDate start = LocalDate.parse(startDate, dateFormatter);
        LocalDate end = LocalDate.parse(endDate, dateFormatter);

        List<Transaction> expenses = transactions.stream()
                .filter(t -> {
                    LocalDate transactionDate = LocalDate.parse(t.getDate(), dateFormatter);
                    return t.getAmount() < 0 &&
                            !transactionDate.isBefore(start) &&
                            !transactionDate.isAfter(end);
                })
                .collect(Collectors.toList());

        Transaction highest = expenses.stream()
                .max(Comparator.comparingDouble(Transaction::getAmount))
                .orElse(null);

        Transaction lowest = expenses.stream()
                .min(Comparator.comparingDouble(Transaction::getAmount))
                .orElse(null);

        return new ExpenseResult(highest, lowest);
    }
    @Getter
    @AllArgsConstructor
    public static class ExpenseResult {
        private final Transaction highest;
        private final Transaction lowest;

    }

    // Тут будуть інші методи для аналізу транзакцій
}
