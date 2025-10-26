package net.javaguidensbanking.Controller;

import java.util.List;
import java.util.Map; // ✅ correct import

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import net.javaguidensbanking.dto.AccountDto;
import net.javaguidensbanking.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
	
	private final AccountService accountService;

	public AccountController(AccountService accountService) {
		this.accountService = accountService;
	}
	
	@PostMapping
	public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto) {
		AccountDto savedAccount = accountService.createAccount(accountDto); // ✅ lowercase service object
		return new ResponseEntity<>(savedAccount, HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")	
	public ResponseEntity<AccountDto> getAccountById(@PathVariable Long id) {
		AccountDto accountDto = accountService.getAccountById(id); // ✅ lowercase
		return ResponseEntity.ok(accountDto);
	}

	@PutMapping("/{id}/deposit")
	public ResponseEntity<AccountDto> deposit(@PathVariable Long id,
			                 @RequestBody Map<String, Double> request) { // ✅ corrected generic type
		Double amount = request.get("amount");
		AccountDto accountDto = accountService.deposit(id, amount); // ✅ lowercase
		return ResponseEntity.ok(accountDto);
	}
	
	
	@PutMapping("/{id}/withdraw")
	public ResponseEntity<AccountDto> withdraw(@PathVariable Long id,
			                 @RequestBody Map<String, Double> request) {
		Double amount = request.get("amount");
		AccountDto accountDto = accountService.withdraw(id, amount);
		return ResponseEntity.ok(accountDto);
	}
	
	@GetMapping
	public ResponseEntity<List<AccountDto>> getAllAccounts() {
		List<AccountDto> accounts = accountService.getAllAccounts();
        return ResponseEntity.ok(accounts);
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteAccount(@PathVariable Long id) { // ✅ added @PathVariable
		accountService.deleteAccount(id);
		return ResponseEntity.ok("Account deleted successfully!");
	}
}
