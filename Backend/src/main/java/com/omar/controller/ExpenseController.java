package com.omar.controller;

import com.omar.model.Expense;
import com.omar.service.ExpenseService; // Fixed import
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "http://localhost:3000")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    // Get all expenses
    @GetMapping
    public List<Expense> getAllExpenses() {
        return expenseService.getAllExpenses();
    }

    // Get expense by ID
    @GetMapping("/{id}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable Long id) {
        Expense expense = expenseService.getExpenseById(id);
        return ResponseEntity.ok(expense);
    }

    // Create new expense
    @PostMapping
    public Expense createExpense(@Valid @RequestBody Expense expense) {
        return expenseService.createExpense(expense);
    }

    // Update existing expense
    @PutMapping("/{id}")
    public ResponseEntity<Expense> updateExpense(@PathVariable Long id, @Valid @RequestBody Expense expenseDetails) {
        Expense updatedExpense = expenseService.updateExpense(id, expenseDetails);
        return ResponseEntity.ok(updatedExpense);
    }

    // Delete expense
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
        return ResponseEntity.ok().build();
    }

    // Get expenses by category
    @GetMapping("/category/{category}")
    public List<Expense> getExpensesByCategory(@PathVariable String category) {
        return expenseService.getExpensesByCategory(category);
    }

    // Get expenses by date range
    @GetMapping("/date-range")
    public List<Expense> getExpensesByDateRange(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        return expenseService.getExpensesByDateRange(startDate, endDate);
    }

    // Get total expenses
    @GetMapping("/total")
    public ResponseEntity<Map<String, Double>> getTotalExpenses() {
        Double total = expenseService.getTotalExpenses();
        return ResponseEntity.ok(Map.of("total", total));
    }

    // Get expenses by category summary
    @GetMapping("/summary/category")
    public ResponseEntity<Map<String, Double>> getExpensesByCategorySummary() {
        Map<String, Double> summary = expenseService.getTotalExpensesByCategory();
        return ResponseEntity.ok(summary);
    }

    // Get monthly summary
    @GetMapping("/summary/monthly")
    public ResponseEntity<Map<String, Double>> getMonthlySummary() {
        Map<String, Double> summary = expenseService.getMonthlyExpenseSummary();
        return ResponseEntity.ok(summary);
    }
}