package com.example.SmartExpenseTrackerApplication.service;

import org.springframework.stereotype.Service;

import com.example.SmartExpenseTrackerApplication.exception.ExpenseNotFoundException;
import com.example.SmartExpenseTrackerApplication.model.Expense;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    private final List<Expense> expenses = new ArrayList<>();
    public List<Expense> addAll(List<Expense> expenseList) {
        expenses.addAll(expenseList);
        return expenseList;
    }
    public Expense addExpense(Expense expense) {
        expenses.add(expense);
        return expense;
    }
    public List<Expense> getAllExpenses() {
        return expenses;
    }
    public List<Expense> getByCategory(String category) {
        return expenses.stream()
                .filter(e -> e.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }
    public double getTotalExpense() {
        return expenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }
    public double getCategoryTotal(String category) {
        return expenses.stream()
                .filter(e -> e.getCategory().equalsIgnoreCase(category))
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    public void deleteExpense(Long id) {
        Expense expense = expenses.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->new ExpenseNotFoundException("Expense with ID " + id + " not found"));

        expenses.remove(expense);
    }
    public Expense getExpenseById(Long id) {

        return expenses.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->new ExpenseNotFoundException("Expense with ID " + id + " not found"));
    }
}