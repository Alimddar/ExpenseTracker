package com.example.expense_tracker.service;

import com.example.expense_tracker.model.Expense;
import com.example.expense_tracker.model.Category;
import com.example.expense_tracker.repository.ExpenseRepository;
import com.example.expense_tracker.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.HashMap;
import java.util.Map;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    public Optional<Expense> getExpenseById(Long id) {
        return expenseRepository.findById(id);
    }

    public Expense createExpense(Expense expense) {
        if (expense.getCategory() == null || expense.getCategory().getId() == null) {
            throw new RuntimeException("Category is required");
        }

        Category category = categoryRepository.findById(expense.getCategory().getId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        expense.setCategory(category);
        if (expense.getDate() == null) {
            expense.setDate(LocalDateTime.now());
        }
        return expenseRepository.save(expense);
    }

    public Expense updateExpense(Long id, Expense expenseDetails) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found with id: " + id));

        expense.setDescription(expenseDetails.getDescription());
        expense.setAmount(expenseDetails.getAmount());
        expense.setDate(expenseDetails.getDate());

        if (expenseDetails.getCategory() != null && expenseDetails.getCategory().getId() != null) {
            Category category = categoryRepository.findById(expenseDetails.getCategory().getId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            expense.setCategory(category);
        }

        return expenseRepository.save(expense);
    }

    public void deleteExpense(Long id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found with id: " + id));
        expenseRepository.delete(expense);
    }

    public List<Expense> getExpensesByCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        return expenseRepository.findByCategory(category);
    }

    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();

        Double total = expenseRepository.getTotalExpenses();
        stats.put("total", total != null ? total : 0.0);

        Double average = expenseRepository.getAverageExpense();
        stats.put("average", average != null ? average : 0.0);

        return stats;
    }

    public Map<String, Object> getDailyStatistics() {
        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
        LocalDateTime endOfDay = LocalDate.now().atTime(23, 59, 59);

        Double total = expenseRepository.getTotalBetweenDates(startOfDay, endOfDay);
        List<Expense> expenses = expenseRepository.findByDateBetween(startOfDay, endOfDay);

        Map<String, Object> stats = new HashMap<>();
        stats.put("total", total != null ? total : 0.0);
        stats.put("count", expenses.size());
        stats.put("expenses", expenses);

        return stats;
    }

    public Map<String, Object> getMonthlyStatistics() {
        LocalDateTime startOfMonth = LocalDate.now().withDayOfMonth(1).atStartOfDay();
        LocalDateTime endOfMonth = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth()).atTime(23, 59, 59);

        Double total = expenseRepository.getTotalBetweenDates(startOfMonth, endOfMonth);
        List<Expense> expenses = expenseRepository.findByDateBetween(startOfMonth, endOfMonth);

        Map<String, Object> stats = new HashMap<>();
        stats.put("total", total != null ? total : 0.0);
        stats.put("count", expenses.size());
        stats.put("expenses", expenses);

        return stats;
    }

    public Map<String, Double> getCategoryStatistics() {
        Map<String, Double> categoryStats = new HashMap<>();
        List<Category> categories = categoryRepository.findAll();

        for (Category category : categories) {
            Double total = expenseRepository.getTotalByCategory(category);
            categoryStats.put(category.getName(), total != null ? total : 0.0);
        }

        return categoryStats;
    }
}
