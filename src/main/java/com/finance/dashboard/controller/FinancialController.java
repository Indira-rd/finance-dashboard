
package com.finance.dashboard.controller;

import com.finance.dashboard.entity.FinancialRecord;
import com.finance.dashboard.service.FinancialService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/records")
public class FinancialController {

    private final FinancialService service;

    public FinancialController(FinancialService service){
        this.service=service;
    }

    @PostMapping
    public FinancialRecord create(@RequestBody FinancialRecord r){
        return service.create(r);
    }

    @GetMapping
    public List<FinancialRecord> get(){
        return service.getAll();
    }

    @GetMapping("/summary")
    public String summary(){
        return "Income: "+service.totalIncome()+" Expense: "+service.totalExpense();
    }
}
