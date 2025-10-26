package net.javaguidensbanking.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import net.javaguidensbanking.Entity.Account;

public interface AccountRepository extends JpaRepository<Account,Long> {
	
	
	

}
