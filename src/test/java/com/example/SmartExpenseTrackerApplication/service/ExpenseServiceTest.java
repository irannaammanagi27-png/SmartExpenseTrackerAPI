package com.example.SmartExpenseTrackerApplication.service;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.SmartExpenseTrackerApplication.exception.ExpenseNotFoundException;
import com.example.SmartExpenseTrackerApplication.model.Expense;

public class ExpenseServiceTest {

    private ExpenseService expenseService;

    @BeforeEach
    void setUp() {
        expenseService = new ExpenseService();

        expenseService.addExpense(
                new Expense(1L, "Lunch", 200, "Food", LocalDate.now()));

        expenseService.addExpense(
                new Expense(2L, "Bus", 50, "Travel", LocalDate.now()));
    }

    @Test
    void testAddExpense() {

        Expense expense = new Expense(
                3L,
                "Movie",
                300,
                "Entertainment",
                LocalDate.now());

        Expense saved = expenseService.addExpense(expense);

        assertEquals("Movie", saved.getTitle());
        assertEquals(3, expenseService.getAllExpenses().size());
    }

    @Test
    void testGetAllExpenses() {

        assertEquals(2, expenseService.getAllExpenses().size());
    }

    @Test
    void testGetByCategory() {

        assertEquals(1,
                expenseService.getByCategory("Food").size());
    }

    @Test
    void testGetTotalExpense() {

        assertEquals(250,
                expenseService.getTotalExpense());
    }

    @Test
    void testCategoryTotal() {

        assertEquals(200,
                expenseService.getCategoryTotal("Food"));
    }

    @Test
    void testDeleteExpense() {

        expenseService.deleteExpense(1L);

        assertEquals(1,
                expenseService.getAllExpenses().size());
    }

    @Test
    void testDeleteExpenseNotFound() {

        assertThrows(
                ExpenseNotFoundException.class,
                () -> expenseService.deleteExpense(100L));
    }

    @Test
    void testGetExpenseById() {

        Expense expense = expenseService.getExpenseById(1L);

        assertEquals("Lunch", expense.getTitle());
    }
}