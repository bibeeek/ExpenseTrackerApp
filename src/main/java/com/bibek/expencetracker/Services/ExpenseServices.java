package com.bibek.expencetracker.Services;


import com.bibek.expencetracker.Dto.ExpenseSummary;
import com.bibek.expencetracker.Entity.Expence;
import com.bibek.expencetracker.ExpenseCategory.ExpenseCategory;
import com.bibek.expencetracker.Repository.ExpenseRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class ExpenseServices {


    @Autowired
    private ExpenseRepository expenseRepository;


    public void addExpense(Expence expence, ObjectId userId) {

        try {

            if (expence.getAmount() < 0) {
                throw new RuntimeException("Amount Can't be Non-negative");
            }
            expence.setDate(LocalDateTime.now());
            expence.setCreatedAt(LocalDateTime.now());
            expence.setUserId(userId);

            expenseRepository.save(expence);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e.getMessage());
        }


    }


    public Expence updateExpense(Expence expence) {
        try {
            if (expence.getAmount() < 0) {
                throw new RuntimeException("Amount Can't be Non-negative");
            }
            expenseRepository.save(expence);

            return expence;

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e.getMessage());
        }


    }

    public boolean deleteExpense(ObjectId id,ObjectId userId) {
        long deleted= expenseRepository.deleteByIdAndUserId(id, userId);
        return deleted>0;
    }

    //fetch based on category or amount or date with order
    public List<Expence> fetchAllExpense(ObjectId user, ExpenseCategory category, String sortBy, String order, LocalDate start, LocalDate end) {
//Sort is spring data mongodb class, .unsorted=this create a sort obj that tells mongodb , dont aply any sorting
        //like if user didnt define sortby the query will just return result in the default order


        //we use just localdate to show expenses using just date and not the other value which localdatetime gave
        //localdatetime gives exact moment

        LocalDateTime startDateTime=null;
        LocalDateTime endDateTime=null;

        //cuz user may only send start or end or nothing

        if (start!=null){
            startDateTime=start.atStartOfDay();
        }
        if (end!=null){
            endDateTime=end.atTime(23,59,59);
        }

        Sort sort = Sort.unsorted();
        if (sortBy != null) {
            sort = Sort.by(sortBy);
            if ("desc".equalsIgnoreCase(order)) {
                sort = sort.descending();
            } else {
                sort = sort.ascending();
            }

        }
        if (category != null && startDateTime != null && endDateTime != null) {
            return expenseRepository
                    .findByUserIdAndCategoryAndDateBetween(
                            user, category, startDateTime, endDateTime, sort);

        } else if (category != null && startDateTime != null) {
            return expenseRepository
                    .findByUserIdAndCategoryAndDateAfter(
                            user, category, startDateTime, sort);

        } else if (category != null) {
            return expenseRepository
                    .findByUserIdAndCategory(user, category, sort);

        } else if (startDateTime != null && endDateTime != null) {
            return expenseRepository
                    .findByUserIdAndDateBetween(
                            user, startDateTime, endDateTime, sort);

        } else if (startDateTime != null) {
            return expenseRepository
                    .findByUserIdAndDateAfter(
                            user, startDateTime, sort);

        } else {
            return expenseRepository
                    .findByUserId(user, sort);
        }


    }


    //for update
    public Optional<Expence> fetchExpense(ObjectId expenseId, ObjectId userId) {
        return expenseRepository.findByIdAndUserId(expenseId,userId);
    }


    public Object calculateExpenses(ObjectId userId, ExpenseCategory category, boolean perCategory) {
        //used object as it provides flexibilitty
        //the method can return 3 diff thing, singletoal,total for specific, total per cateogory list
        Sort sort = Sort.unsorted();

        if (category != null) {
            //for specific category
            List<Expence> expenses = expenseRepository.findByUserIdAndCategory(userId, category, sort);

            double total = 0;
            for (Expence exp : expenses) {
                total += exp.getAmount();
            }
            return new ExpenseSummary(category, total);
        } else if (perCategory) {
            //  Total of all categories
            List<ExpenseSummary> summaries = new ArrayList<>();
            for (ExpenseCategory c : ExpenseCategory.values()) {
                List<Expence> expenses = expenseRepository.findByUserIdAndCategory(userId, c, sort);
                double total = 0;
                for (Expence exp : expenses) {
                    total += exp.getAmount();
                }
                if (total > 0) {
                    summaries.add(new ExpenseSummary(c, total));
                }
            }
            return summaries;
        } else {
            //  Total together
            List<Expence> expenses = expenseRepository.findByUserId(userId, sort);

            //alternatve method using streams
            double total = expenses.stream().mapToDouble(Expence::getAmount).sum();
            return new ExpenseSummary(total);  // category = null
        }
    }
}






//also add expenses before the date pani







