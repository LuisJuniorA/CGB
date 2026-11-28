package cgb.transfert.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cgb.transfert.Dto.LogDTO;
import cgb.transfert.Entity.Account;
import cgb.transfert.Entity.Action.Type;
import cgb.transfert.Exception.CreateException;
import cgb.transfert.Exception.CreateException.FailureType;
import cgb.transfert.Exception.ExceptionInvalidIBAN;
import cgb.transfert.Repository.AccountRepository;
import cgb.transfert.Utils.CGBIbanValidator;
import cgb.transfert.Utils.Logger;

@Service
public class AccountService {

	private AccountRepository accountRepository;
	private final Logger logger;
	
	@Autowired
	public AccountService(AccountRepository accountRepository, Logger logger) {
		this.accountRepository = accountRepository;
		this.logger = logger;
	}

	public Account createAccount(Account account) throws CreateException {
		try {
			CGBIbanValidator.getInstanceValidator().isIbanValide(account.getAccountNumber());
			if (accountRepository.findById(account.getAccountNumber()).isPresent()) {
				logger.log(new LogDTO(Type.EXECUTE, FailureType.IBANALREADYEXIST.toString(), "ACCOUNT", account.getAccountNumber()));
				throw new CreateException(FailureType.IBANALREADYEXIST);
			}
			Account rv = accountRepository.save(account);
			logger.log(new LogDTO(Type.EXECUTE, "SUCCESS", "ACCOUNT", account.getAccountNumber()));
			return rv;
			
		} catch (ExceptionInvalidIBAN e) {
			logger.log(new LogDTO(Type.CREATE, FailureType.INVALIDIBAN.toString(), "ACCOUNT", account.getAccountNumber()));
			throw new CreateException(FailureType.INVALIDIBAN);
		}
	}

	public void deleteAccount(String id) {
		logger.log(new LogDTO(Type.DELETE, "Deleting an account", "ACCOUNT", String.valueOf(id)));
		accountRepository.deleteById(id);
	}

	public Long countAccountInDatabase() {
		return accountRepository.count();
	}

	public Optional<Account> findAccountById(String id) {
		logger.log(new LogDTO(Type.READ, "Accessing", "ACCOUNT", String.valueOf(id)));
			return accountRepository.findById(id);
	}
}
