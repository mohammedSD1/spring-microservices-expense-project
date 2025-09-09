
package com.ExpenseService.ExpenseService.services;
import com.ExpenseService.ExpenseService.VO.ResponseTemplateVO;
import com.ExpenseService.ExpenseService.VO.User;
import com.ExpenseService.ExpenseService.models.Expense;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

/**
 *
 * @author Mohammed
 */
@Service
public class ExpenseService {
        @Autowired
        private ExpenseRepository expenseRepository;
        @Autowired
        private RestTemplate restTemplate;

    public List<> GetAllexpenses() {
        return this.expenseRepository.findAll();
    }

    public Expense GetExpenseById(Long id) {
        return this.expenseRepository.findById(id).get();
    }

    public Expense addExpense(Expense expense) {
        return this.expenseRepository.save(expense);
    }
    
    public ResponseTemplateVO getExpenseWithUserByExpenseId(Long ExpenseId){
           Expense expense = this.GetExpenseById(ExpenseId);
           User user = this.restTemplate
                   .getForObject("http://localhost:9001/users/"+Expense.getExpense_id(),User.class);
           
           ResponseTemplateVO vo =new ResponseTemplateVO();
           
           vo.setExpense(expense);
           vo.setUser(user);
           return vo;
    }
}
