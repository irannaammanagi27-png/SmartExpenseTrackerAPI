package com.example.SmartExpenseTrackerApplication.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.example.SmartExpenseTrackerApplication.model.Expense;
import com.example.SmartExpenseTrackerApplication.service.ExpenseService;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(ExpenseController.class)
class ExpenseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ExpenseService expenseService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddExpense() throws Exception {

        Expense expense = new Expense(
                1L,
                "Lunch",
                200,
                "Food",
                LocalDate.now());

        when(expenseService.addExpense(any(Expense.class)))
                .thenReturn(expense);

        mockMvc.perform(post("/expenses")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(expense)))
                .andExpect(status().isCreated());
    }

    @Test
    void testGetAllExpenses() throws Exception {

        List<Expense> expenses = List.of(
                new Expense(1L, "Lunch", 200, "Food", LocalDate.now()));

        when(expenseService.getAllExpenses())
                .thenReturn(expenses);

        mockMvc.perform(get("/expenses"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetByCategory() throws Exception {

        when(expenseService.getByCategory("Food"))
                .thenReturn(List.of());

        mockMvc.perform(get("/expenses/category/Food"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetTotalExpense() throws Exception {

        when(expenseService.getTotalExpense())
                .thenReturn(250.0);

        mockMvc.perform(get("/expenses/total"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetCategoryTotal() throws Exception {

        when(expenseService.getCategoryTotal("Food"))
                .thenReturn(200.0);

        mockMvc.perform(get("/expenses/total/Food"))
                .andExpect(status().isOk());
    }

    @Test
    void testDeleteExpense() throws Exception {

        doNothing().when(expenseService).deleteExpense(1L);

        mockMvc.perform(delete("/expenses/1"))
                .andExpect(status().isOk());
    }
}