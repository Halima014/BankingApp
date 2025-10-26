package net.javaguidensbanking.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import net.javaguidensbanking.Entity.Account;
import net.javaguidensbanking.Repository.AccountRepository;
import net.javaguidensbanking.dto.AccountDto;
import net.javaguidensbanking.service.AccountService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    @Autowired
    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

   
    public AccountDto createAccount(AccountDto accountDto) {
        Account account = new Account();
        account.setName(accountDto.getName());
        account.setBalance(accountDto.getBalance()); // ✅ spelling fixed

        Account savedAccount = accountRepository.save(account);

        AccountDto response = new AccountDto(null, null, 0);
        response.setId(savedAccount.getId());
        response.setName(savedAccount.getName());
        response.setBalance(savedAccount.getBalance()); // ✅ spelling fixed

        return response;
    }

    public AccountDto getAccountById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));

        AccountDto dto = new AccountDto(id, null, id);
        dto.setId(account.getId());
        dto.setName(account.getName());
        dto.setBalance(account.getBalance());
        return dto;
    }

    public AccountDto deposit(Long id, double amount) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));

        account.setBalance(account.getBalance() + amount);
        Account updated = accountRepository.save(account);

        return new AccountDto(updated.getId(), updated.getName(), updated.getBalance());
    }

    // ✅ Withdraw amount
    public AccountDto withdraw(Long id, double amount) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance!");
        }

        account.setBalance(account.getBalance() - amount);
        Account updated = accountRepository.save(account);

        return new AccountDto(updated.getId(), updated.getName(), updated.getBalance());
    }

    public List<AccountDto> getAllAccounts() {
        return accountRepository.findAll().stream()
                .map(account -> new AccountDto(account.getId(), account.getName(), account.getBalance()))
                .collect(Collectors.toList());
    }

    
    public void deleteAccount(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
        accountRepository.delete(account);
    }
}
