package com.mysite.expense.controller;

import com.mysite.expense.dto.ExpenseFilterDTO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class ExpenseFilterController {

    @GetMapping("/fillterExpenses")
    public String filterExpenses(@ModelAttribute("filter") ExpenseFilterDTO expenseFilterDTO) {
        System.out.println(expenseFilterDTO);
        return "expenses-list";
    }
}