import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.example.expensetracker.model.Expense;
import com.example.expensetracker.service.ExpenseService;

import java.util.List;

public class ExpenseServiceTest {

    private ExpenseService expenseService;

    @BeforeEach
    public void setUp() {
        expenseService = new ExpenseService();
    }

    @Test
    public void testAddExpense() {
        Expense expense = new Expense(100.0, "Food", "2023-10-01", "Lunch");
        expenseService.addExpense(expense);
        List<Expense> expenses = expenseService.getAllExpenses();
        assertEquals(1, expenses.size());
        assertEquals(expense, expenses.get(0));
    }

    @Test
    public void testGetAllExpenses() {
        Expense expense1 = new Expense(50.0, "Transport", "2023-10-02", "Bus fare");
        Expense expense2 = new Expense(200.0, "Entertainment", "2023-10-03", "Movie ticket");
        expenseService.addExpense(expense1);
        expenseService.addExpense(expense2);
        
        List<Expense> expenses = expenseService.getAllExpenses();
        assertEquals(2, expenses.size());
    }

    @Test
    public void testGetExpensesByCategory() {
        Expense expense1 = new Expense(150.0, "Food", "2023-10-04", "Dinner");
        Expense expense2 = new Expense(75.0, "Food", "2023-10-05", "Breakfast");
        Expense expense3 = new Expense(100.0, "Transport", "2023-10-06", "Taxi");
        expenseService.addExpense(expense1);
        expenseService.addExpense(expense2);
        expenseService.addExpense(expense3);
        
        List<Expense> foodExpenses = expenseService.getExpensesByCategory("Food");
        assertEquals(2, foodExpenses.size());
    }
}