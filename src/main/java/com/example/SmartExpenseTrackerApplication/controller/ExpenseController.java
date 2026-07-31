package com.example.SmartExpenseTrackerApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.SmartExpenseTrackerApplication.model.Expense;
import com.example.SmartExpenseTrackerApplication.service.ExpenseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping("/addAll")
    public ResponseEntity<List<Expense>> addAll(@Valid @RequestBody List<Expense> expenseList) {
        return new ResponseEntity<>(expenseService.addAll(expenseList), HttpStatus.CREATED);
    }
    @PostMapping
    public ResponseEntity<Expense> addExpense( @Valid @RequestBody Expense expense) {
        return new ResponseEntity<>(expenseService.addExpense(expense),HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Expense>> getAllExpenses() {
        return ResponseEntity.ok(expenseService.getAllExpenses());
    }
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Expense>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(expenseService.getByCategory(category));
    }
    @GetMapping("/total")
    public ResponseEntity<Double> getTotalExpense() {
        return ResponseEntity.ok(expenseService.getTotalExpense());
    }
    @GetMapping("/total/{category}")
    public ResponseEntity<Double> getCategoryTotal(@PathVariable String category) {
        return ResponseEntity.ok(expenseService.getCategoryTotal(category));
    }
    @GetMapping("/{id}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable Long id) {
        return ResponseEntity.ok(expenseService.getExpenseById(id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
        return ResponseEntity.ok("Expense deleted successfully.");
    }
}