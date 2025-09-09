package com.ExpenseService.ExpenseService.controllers;

import com.ExpenseService.ExpenseService.VO.ResponseTemplateVO;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

/**
 *
 * @author Mohammed
 *
 *
 */
@RestController
@RequestMapping("/Expenses")
public class ExpenseControllers{

    @Autowired
    private ExpenseService expenseService;

    @GetMapping("/")
    public ResponseEntity<List<Expense>> showAllExpenses() {
        List<Expense> Expenses = this.expenseService.GetAllexpenses();
        return new ResponseEntity(Expenses, HttpStatus.OK);
    }
//    @GetMapping("/{id}")
//    public ResponseEntity<Expense> GetExpenseById() {
//        Expense retrievedExpense= this.expenseService.GetExpenseById();
//        return new ResponseEntity<>(retrievedExpense, HttpStatus.OK);
//    }

    @PostMapping("/add")
    public ResponseEntity<Expense> addExpense() {
        Expense NewExpense = this.expenseService.addExpense();
        return new ResponseEntity<>(NewExpense, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
     public ResponseEntity<ResponseTemplateVO> GetExpensewithUserByExpenseId(@pathVarable("id") Long ExpenseId){
      ResponseTemplateVO vo = this.
              expenseService.getExpenseWithUserByExpenseId(ExpenseId);
      return new ResponseEntity<>(vo,HttpStatus.OK);
     }

}
