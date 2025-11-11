package com.example.expense_tracker.repository;

import com.example.expense_tracker.model.Expense;
import com.example.expense_tracker.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByCategory(Category category);

    List<Expense> findByDateBetween(LocalDateTime start, LocalDateTime end);

    List<Expense> findByCategoryAndDateBetween(Category category, LocalDateTime start, LocalDateTime end);

    @Query("SELECT SUM(e.amount) FROM Expense e")
    Double getTotalExpenses();

    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.category = :category")
    Double getTotalByCategory(Category category);

    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.date BETWEEN :start AND :end")
    Double getTotalBetweenDates(LocalDateTime start, LocalDateTime end);

    @Query("SELECT AVG(e.amount) FROM Expense e")
    Double getAverageExpense();
}
