package cgb.transfert.Utils;

import cgb.transfert.Entity.Account;
import cgb.transfert.Entity.Customer;
import cgb.transfert.Entity.Lot;
import cgb.transfert.Entity.Transfer;
import cgb.transfert.Entity.User;
import cgb.transfert.Entity.Virement;
import cgb.transfert.Repository.UserRepository;
import cgb.transfert.Service.AccountService;
import cgb.transfert.Service.LotService;
import cgb.transfert.Service.RecipientAccountService;
import cgb.transfert.Service.TransferService;
import cgb.transfert.Service.VirementService;

import java.security.Principal;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
public class AccessControl {

	private final UserRepository userRepository;
	private final LotService lotService;
	private final RecipientAccountService recipientAccountService;
	private final VirementService virementService;
	private final TransferService transferService;
	private final AccountService accountService;

	public AccessControl(UserRepository userRepository, LotService lotService,
			RecipientAccountService recipientAccountService, VirementService virementService,
			TransferService transferService, AccountService accountService) {
		this.userRepository = userRepository;
		this.lotService = lotService;
		this.recipientAccountService = recipientAccountService;
		this.virementService = virementService;
		this.transferService = transferService;
		this.accountService = accountService;
	}

	public boolean isUserOfCustomer(Authentication authentication, Long customerId) {
		String username = authentication.getName();
		return userRepository.findByUsername(username).map(user -> user.getCustomer().getId().equals(customerId))
				.orElse(false);
	}

	public boolean isAccountOfCustomer(Authentication authentication, String accountId) {
		String username = authentication.getName();
		Customer customer = userRepository.findByUsername(username).get().getCustomer();
		for (Account account : customer.getAccounts()) {
			if (account.getAccountNumber().equals(accountId)) {
				return true;
			}
		}
		return false;
	}

	public boolean isRecipientAccountOfCustomer(Authentication authentication, String accountId) {
		String username = authentication.getName();
		return userRepository.findByUsername(username)
				.map(user -> user.getCustomer().getId()
						.equals(recipientAccountService
								.getCustomerByAccount(accountService.findAccountById(accountId).get()).getId()))
				.orElse(false);
	}
	

	public boolean isLotOfCustomer(Authentication authentication, Long lotId) {
		String username = authentication.getName();
		Lot lot = lotService.getLot(lotId);
		Customer customer = userRepository.findByUsername(username).get().getCustomer();
		for (Account account : customer.getAccounts()) {
			if (account.getAccountNumber().equals(lot.getSourceAccount().getAccountNumber())) {
				return true;
			}
		}
		return false;
	}

	public boolean isVirementOfCustomer(Authentication authentication, Long virementId) {
		String username = authentication.getName();
		Virement v = virementService.getVirement(virementId);
		Customer customer = userRepository.findByUsername(username).get().getCustomer();
		for (Account account : customer.getAccounts()) {
			if (account.getAccountNumber().equals(v.getSourceAccount().getAccountNumber())) {
				return true;
			}
		}
		return false;
	}

	public boolean isTranfertOfCustomer(Authentication authentication, Long transfertId) {
		String username = authentication.getName();
		Transfer t = transferService.getTransfer(transfertId);
		Customer customer = userRepository.findByUsername(username).get().getCustomer();
		for (Account account : customer.getAccounts()) {
			if (account.getAccountNumber().equals(t.getSourceAccountNumber())) {
				return true;
			}
		}
		return false;
	}

	public boolean isUserOfCustomerBis(Authentication authentication, Long customerId) {
		String username = authentication.getName();
		User user = (userRepository.findByUsername(username)).orElse(null);
		return user == null ? false : user.getCustomer().getId().equals(customerId);
	}
}