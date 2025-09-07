package com.omar.service;

import com.omar.model.Expense; // Updated import
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface ExpenseService {

    // Basic CRUD operations
    List<Expense> getAllExpenses();
    Expense getExpenseById(Long id);
    Expense createExpense(Expense expense);
    Expense updateExpense(Long id, Expense expense);
    void deleteExpense(Long id);

    // Additional business logic methods
    List<Expense> getExpensesByCategory(String category);
    List<Expense> getExpensesByDateRange(LocalDate startDate, LocalDate endDate);
    List<Expense> getExpensesByCategoryAndDateRange(String category, LocalDate startDate, LocalDate endDate);
    Double getTotalExpenses();
    Map<String, Double> getTotalExpensesByCategory();
    Map<String, Double> getMonthlyExpenseSummary();
}