
package com.ExpenseService.ExpenseService.VO;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;



/**
 *
 * @author Mohammed
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
     private Long id;
    private String name;
    private String email;
    private String password;
}
