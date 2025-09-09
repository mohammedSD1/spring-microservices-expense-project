
package com.ExpenseService.ExpenseService.models;
import jakarta.persistence.*; // ÅÐÇ Spring Boot 3+
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;


/**
 *
 * @author Mohammed
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Expense {
    @Id
    @GeneratedValue(Strategy = GenerationType.AUTO)
    private Long id;
    private String user_id;
    private String category;
    private double amount;
    private String description;
    private Data date;
}
