package com.bibek.expencetracker.Controller;


import com.bibek.expencetracker.Entity.Expence;
import com.bibek.expencetracker.Entity.User;
import com.bibek.expencetracker.ExpenseCategory.ExpenseCategory;

import com.bibek.expencetracker.Repository.ExpenseRepository;
import com.bibek.expencetracker.Repository.UserRepository;
import com.bibek.expencetracker.Services.ExpenseServices;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/expense")
public class ExpenseController {

    @Autowired
    private ExpenseServices expenseServices;





    @PostMapping()
    public ResponseEntity<?> addExpense(@RequestBody Expence expence){
try {
    Authentication authentication= SecurityContextHolder.getContext().getAuthentication();

    User user= (User) authentication.getPrincipal();


    if (expence.getAmount()<0){
     throw new RuntimeException("amt cant be -ve");
    }
    expenseServices.addExpense(expence,user.getObjectId());
    return new  ResponseEntity<>(HttpStatus.OK);
}
catch (Exception e){
    e.printStackTrace();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());

}

    }


    @GetMapping("/user")
    public List<Expence> seeExpenseBasedOnUserPreference(

            @RequestParam(required = false) ExpenseCategory category,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false,defaultValue = "asc") String order,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate start,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate end
            ){


        //@datetimeformat =spring receives string from http , spring must know how to conver that string so without
        //this spring guess may fail, iso.date tells spring,this string is in yyyy-mm-dd format and then in convers
        // this to localdate()

        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();

        User user= (User) authentication.getPrincipal();
            return expenseServices.fetchAllExpense(user.getObjectId(),category,sortBy,order,start,end);

    }

    @GetMapping("/total/user")
    public ResponseEntity<?> getTotal(

            @RequestParam(required = false) ExpenseCategory category,
            @RequestParam(required = false) boolean perCategory) {
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();

        User user= (User) authentication.getPrincipal();
        Object result = expenseServices.calculateExpenses(user.getObjectId(), category, perCategory);
        return ResponseEntity.ok(result);
    }





    @PutMapping("/user/{expenseid}")
    public ResponseEntity<?> updateExpence(@PathVariable ObjectId expenseid, @RequestBody Expence upexpence){


        try {
            Authentication authentication= SecurityContextHolder.getContext().getAuthentication();

            User user= (User) authentication.getPrincipal();

            Optional<Expence> expence1=expenseServices.fetchExpense(expenseid,user.getObjectId());
            //optional may return an exp or nothing if invaid id so optional is a box,ispresent check if box has value, get opens the box

            if (expence1.isPresent()){

                Expence newExpense= expence1.get();
                if(upexpence.getAmount()<0){
                    throw new RuntimeException("amt -ve");
                }
                newExpense.setAmount(upexpence.getAmount());
                newExpense.setCategory(upexpence.getCategory());
                newExpense.setDescription(upexpence.getDescription());
                expenseServices.updateExpense(newExpense);
                return new ResponseEntity<>(newExpense,HttpStatus.OK);


            }
            else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);

            }

        }
        catch (Exception e){
           return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }


    }

    @DeleteMapping("/{expenseid}")
    public ResponseEntity<?> delete(@PathVariable ObjectId expenseid){


            Authentication authentication= SecurityContextHolder.getContext().getAuthentication();

            User user= (User) authentication.getPrincipal();

            boolean deleted=expenseServices.deleteExpense(expenseid,user.getObjectId());
            if (!deleted){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Expense Not Found");

            }

            return ResponseEntity.status(HttpStatus.OK).body("Deleted Successfully");


    }




}
