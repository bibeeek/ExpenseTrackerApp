package com.bibek.expencetracker.Dto;

import com.bibek.expencetracker.ExpenseCategory.ExpenseCategory;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ExpenseSummary {


    private ExpenseCategory category;
    private double amount;

    public ExpenseSummary(ExpenseCategory category,double amount){
        this.category=category;
        this.amount=amount;
    }
    public ExpenseSummary(double amount)
    {
        this.amount=amount;
    }


}
