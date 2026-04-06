
package com.finance.dashboard.service;

import com.finance.dashboard.entity.FinancialRecord;
import com.finance.dashboard.repository.FinancialRecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FinancialService {

    private final FinancialRecordRepository repo;

    public FinancialService(FinancialRecordRepository repo){
        this.repo=repo;
    }

    public FinancialRecord create(FinancialRecord r){
        return repo.save(r);
    }

    public List<FinancialRecord> getAll(){
        return repo.findAll();
    }

    public double totalIncome(){
        return repo.findAll().stream()
                .filter(r->"INCOME".equalsIgnoreCase(r.getType()))
                .mapToDouble(FinancialRecord::getAmount).sum();
    }

    public double totalExpense(){
        return repo.findAll().stream()
                .filter(r->"EXPENSE".equalsIgnoreCase(r.getType()))
                .mapToDouble(FinancialRecord::getAmount).sum();
    }
}
