package net.javaguidensbanking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountDto {
    private Long id;
    private String accountHolderName;
    private double balance;
    
    public String getName() {
        return this.accountHolderName;
    }

    public void setName(String name) {
        this.accountHolderName = name;
    }
}
