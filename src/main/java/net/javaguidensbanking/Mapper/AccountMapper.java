package net.javaguidensbanking.Mapper;

import net.javaguidensbanking.Entity.Account;
import net.javaguidensbanking.dto.AccountDto;

public class AccountMapper {
	
	public static Account mapToAccount(AccountDto accountDto) {
        return new Account(
            accountDto.getId(),
            accountDto.getAccountHolderName(),
            accountDto.getBalance()
        );
    }

	
	public static AccountDto mapToAccountDto(Account account) {
		AccountDto accountDto = new AccountDto(
				account.getId(),
				account.getAccountHolderName(),
				account.getBalance()
				);
		return accountDto;
			
	}
	

}
