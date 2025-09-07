package com.omar.expensetracker.repository;

import com.omar.model.Expense; // Updated import
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // Find expenses by category
    List<Expense> findByCategory(String category);

    // Find expenses between two dates
    List<Expense> findByDateBetween(LocalDate startDate, LocalDate endDate);

    // Find expenses by category and date range
    List<Expense> findByCategoryAndDateBetween(String category, LocalDate startDate, LocalDate endDate);

    // Find expenses with amount greater than
    List<Expense> findByAmountGreaterThan(Double amount);

    // Find expenses with amount less than
    List<Expense> findByAmountLessThan(Double amount);

    // Custom query to get total expenses by category
    @Query("SELECT e.category, SUM(e.amount) FROM Expense e GROUP BY e.category")
    List<Object[]> getTotalAmountByCategory();

    // Custom query to get monthly expenses
    @Query("SELECT FUNCTION('MONTH', e.date), FUNCTION('YEAR', e.date), SUM(e.amount) " +
            "FROM Expense e GROUP BY FUNCTION('MONTH', e.date), FUNCTION('YEAR', e.date)")
    List<Object[]> getMonthlyExpenses();
}