package cgb.transfert.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import cgb.transfert.Dto.LogDTO;
import cgb.transfert.Entity.Account;
import cgb.transfert.Entity.Customer;
import cgb.transfert.Entity.RecipientAccount;
import cgb.transfert.Entity.Action.Type;
import cgb.transfert.Repository.RecipientAccountRepository;
import cgb.transfert.Utils.Logger;

@Service
public class RecipientAccountService {

	private final RecipientAccountRepository recipientAccountRepository;
	private final Logger logger;


	@Autowired
	public RecipientAccountService(RecipientAccountRepository recipientAccountRepository, Logger logger) {
		this.recipientAccountRepository = recipientAccountRepository;
		this.logger = logger;
	}
	
	public List<Account> getAccountByCustomer(Customer customer){
		List<Account> accounts= new ArrayList<>();
		RecipientAccount example = new RecipientAccount();
		example.setCustomer(customer);
		List<RecipientAccount> recipients = recipientAccountRepository.findAll(Example.of(example));
		recipients.forEach(recipient -> accounts.add(recipient.getAccount()));
    	logger.log(new LogDTO(Type.READ, "Accessing", "RECIPIENTACCOUNT", String.valueOf(customer.getId())));
		return accounts;
	}
	
	public Customer getCustomerByAccount(Account account){
		RecipientAccount example = new RecipientAccount();
		example.setAccount(account);
    	logger.log(new LogDTO(Type.READ, "Accessing", "RECIPIENTACCOUNT", String.valueOf(account.getAccountNumber())));
		return recipientAccountRepository.findOne(Example.of(example)).get().getCustomer();
	}
	
	public RecipientAccount createRecipientAccount(RecipientAccount ra) {
    	logger.log(new LogDTO(Type.CREATE, "Creating", "RECIPIENTACCOUNT", String.valueOf(ra.getCustomer().getId())));
		return recipientAccountRepository.save(ra);
	}
}
