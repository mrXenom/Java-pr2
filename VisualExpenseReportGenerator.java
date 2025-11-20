package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class VisualExpenseReportGenerator {

    private static final double SYMBOL_VALUE = 1000.0;
    private static final String SYMBOL = "*";

    private final List<Transaction> transactions;
    private final DateTimeFormatter dateFormatter;

    public VisualExpenseReportGenerator(List<Transaction> transactions) {
        this.transactions = transactions;
        this.dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    }
    public void generateExpensesByCategoryReport() {
        System.out.println("\nВитрати за категоріями (кожен * = " + SYMBOL_VALUE + " грн):\n");

        Map<String, Double> expensesByCategory = transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .collect(Collectors.groupingBy(
                        Transaction::getDescription,
                        Collectors.summingDouble(Transaction::getAmount)
                ));

        List<Map.Entry<String, Double>> sortedExpenses = expensesByCategory.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toList());

        double totalExpenses = 0;
        for (Map.Entry<String, Double> entry : sortedExpenses) {
            String category = entry.getKey();
            double amount = Math.abs(entry.getValue());
            totalExpenses += amount;

            String visualization = createVisualization(amount);
            System.out.println(category + " " + amount + " " + visualization);
        }

        System.out.println("\nВсього: " + totalExpenses);
    }

    public void generateExpensesByMonthReport() {
        System.out.println("\nВитрати за місяцями (кожен * = " + SYMBOL_VALUE + " грн):\n");

        Map<String, Double> expensesByMonth = transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .collect(Collectors.groupingBy(
                        t -> {
                            LocalDate date = LocalDate.parse(t.getDate(), dateFormatter);
                            return date.format(DateTimeFormatter.ofPattern("MM-yyyy"));
                        },
                        Collectors.summingDouble(Transaction::getAmount)
                ));


        List<Map.Entry<String, Double>> sortedMonths = expensesByMonth.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .collect(Collectors.toList());

        double totalExpenses = 0;
        for (Map.Entry<String, Double> entry : sortedMonths) {
            String monthYear = entry.getKey();
            double amount = Math.abs(entry.getValue());
            totalExpenses += amount;

            String visualization = createVisualization(amount);
            System.out.println(monthYear + " " + amount + " " + visualization);
        }

        System.out.println("\nВсього: " + totalExpenses);
    }

    private String createVisualization(double amount) {
        int symbolCount = (int) Math.round(amount / SYMBOL_VALUE);
        return SYMBOL.repeat(Math.max(0, symbolCount));
    }
}