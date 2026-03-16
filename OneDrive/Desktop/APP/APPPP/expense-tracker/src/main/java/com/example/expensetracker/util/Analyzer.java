public class Analyzer {

    public void generateReport(List<Expense> expenses) {
        // Implementation for generating a report based on the expenses
    }

    public double calculateTotalExpenses(List<Expense> expenses) {
        double total = 0.0;
        for (Expense expense : expenses) {
            total += expense.getAmount();
        }
        return total;
    }
}