package org.example;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String filePath = "https://informer.com.ua/dut/java/pr2.csv";
        TransactionCSVReader csvReader = new TransactionCSVReader();
        List<Transaction> transactions = csvReader.readTransactions(filePath);

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
        TransactionAnalyzer analyzer = new TransactionAnalyzer(transactions);
        TransactionReportGenerator reportGenerator = new TransactionReportGenerator();

        double totalBalance = analyzer.calculateTotalBalance();
        reportGenerator.printBalanceReport(totalBalance);
        String monthYear = "01-2024";
        int transactionsCount = analyzer.countTransactionsByMonth(monthYear);
        reportGenerator.printTransactionsCountByMonth(monthYear, transactionsCount);

        List<Transaction> topExpenses =  analyzer.findTopExpenses();
        reportGenerator.printTopExpensesReport(topExpenses);
        String startDate = "01-12-2023";
        String endDate = "31-01-2024";
        TransactionAnalyzer.ExpenseResult expenseResult =
                analyzer.findHighestAndLowestExpenses(startDate, endDate);
        reportGenerator.printHighestAndLowestExpensesReport(startDate, endDate, expenseResult);
        VisualExpenseReportGenerator visualReportGen =
                new VisualExpenseReportGenerator(transactions);
        visualReportGen.generateExpensesByCategoryReport();
        visualReportGen.generateExpensesByMonthReport();
    }

}
