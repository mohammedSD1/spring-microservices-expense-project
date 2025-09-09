
package com.ExpenseService.ExpenseService.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Mohammed
 */
@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    
}
