package com.Springboot.banking.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.Springboot.banking.dto.AccountDto;
import com.Springboot.banking.entity.Account;
import com.Springboot.banking.mapper.AccountMapper;
import com.Springboot.banking.repository.AccountRepository;
import com.Springboot.banking.service.AccountService;


@Service
public class AccountServiceimpl implements AccountService {
	private AccountRepository accountRepository;
	public AccountServiceimpl(AccountRepository accountRepository) {
		this.accountRepository=accountRepository;
	}

	@Override
	public AccountDto createAccount(AccountDto accountDto) {
		Account account = AccountMapper.mapToAccount(accountDto);
		Account savedAccount = accountRepository.save(account);
		return AccountMapper.mapToAccountDto(savedAccount);
	}

	@Override
	public AccountDto getAccountById(Long id) {
		Account account= accountRepository
				.findById(id)
				.orElseThrow(()-> new RuntimeException("Account Does Not Exists"));
		return AccountMapper.mapToAccountDto(account);
	}

	@Override
	public AccountDto deposit(Long id, double amount) {
		Account account= accountRepository
				.findById(id)
				.orElseThrow(()-> new RuntimeException("Account Does Not Exists"));
		double total= account.getBalance()+amount;
		account.setBalance(total);
		Account savedAccount = accountRepository.save(account);
		return AccountMapper.mapToAccountDto(savedAccount);
	}

	@Override
	public AccountDto withdraw(Long id, double amount) {
		Account account= accountRepository
				.findById(id)
				.orElseThrow(()-> new RuntimeException("Account Does Not Exists"));
		if (account.getBalance()<amount) {
			throw new RuntimeException("Insufficient Amount");
		}
		double total= account.getBalance()-amount;
		account.setBalance(total);
		Account savedAccount= accountRepository.save(account);
		
		return AccountMapper.mapToAccountDto(savedAccount);
	}

	@Override
	public List<AccountDto> getAllAccounts() {
	    List<Account> accounts = accountRepository.findAll();
	    return accounts.stream()
	            .map(account -> AccountMapper.mapToAccountDto(account)) // <-- fix
	            .collect(Collectors.toList());
	}

	@Override
	public void deleteAccount(Long id) {
		Account account= accountRepository
				.findById(id)
				.orElseThrow(()-> new RuntimeException("Account Does Not Exists"));
		accountRepository.deleteById(id);
		
	}

}
