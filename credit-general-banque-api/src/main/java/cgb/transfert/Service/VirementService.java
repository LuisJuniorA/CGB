package cgb.transfert.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import cgb.transfert.Dto.LogDTO;
import cgb.transfert.Entity.Account;
import cgb.transfert.Entity.Action.Type;
import cgb.transfert.Entity.Virement;
import cgb.transfert.Entity.Virement.Etat;
import cgb.transfert.Repository.AccountRepository;
import cgb.transfert.Repository.VirementRepository;
import cgb.transfert.Utils.AccessControl;
import cgb.transfert.Utils.Logger;
import jakarta.transaction.Transactional;

@Service
public class VirementService {
	private final VirementRepository virementRepository;
	private final AccountRepository accountRepository;
	private final Logger logger;
	private final RecipientAccountService recipientAccountService;

	@Autowired
	public VirementService(VirementRepository virementRepository, AccountRepository accountRepository, Logger logger, RecipientAccountService recipientAccountService) {
		this.virementRepository = virementRepository;
		this.accountRepository = accountRepository;
		this.logger = logger;
		this.recipientAccountService = recipientAccountService;

	}

	public Virement getVirement(Long id) {
		logger.log(new LogDTO(Type.READ, "Accessing", "VIREMENT", String.valueOf(id)));
		return this.virementRepository.findById(id).orElseThrow();
	}

	public List<Virement> getVirementsByDates(LocalDate start, LocalDate end) {
		return this.virementRepository.findAllByDateBetween(start, end);
	}

	public List<Virement> getVirementsByAccount(Account account) {
		return this.virementRepository.findAllByDestinationAccount(account);
	}

	@Async
	public void execute(Virement virement) {
		Account source = virement.getSourceAccount();
		Account destination = virement.getDestinationAccount();
		Double amount = virement.getAmount();

		LogDTO log;
		if (source.getSolde() < amount) {
			log = new LogDTO(Type.EXECUTE, "Insufficient funds", "VIREMENT", String.valueOf(virement.getId()));
			virement.setEtat(Etat.FAILED);
		} else if (amount < 0) {
			log = new LogDTO(Type.EXECUTE, "Amount value is not a positive number", "VIREMENT",
					String.valueOf(virement.getId()));
			virement.setEtat(Etat.FAILED);
		} else if (source.equals(destination)) {
			log = new LogDTO(Type.EXECUTE, "Source and Destination are identical", "VIREMENT",
					String.valueOf(virement.getId()));
			virement.setEtat(Etat.FAILED);
		} else if (!recipientAccountService.getCustomerByAccount(virement.getDestinationAccount()).getAccounts().contains(source)) {
			log = new LogDTO(Type.EXECUTE, "Recipient account is not part of the customer", "VIREMENT",
					String.valueOf(virement.getId()));
			virement.setEtat(Etat.FAILED);
		} else {
			try {
				log = new LogDTO(Type.EXECUTE, "Success", "VIREMENT", String.valueOf(virement.getId()));
				accountSoldeSetter(source, destination, amount);
				virement.setEtat(Etat.SUCCESS);
				virement.setDate(LocalDate.now());
			} catch (Exception e) {
				log = new LogDTO(Type.EXECUTE, e.getMessage(), "VIREMENT", String.valueOf(virement.getId()));
				virement.setEtat(Etat.FAILED);
			}
		}

		this.virementRepository.save(virement);
		logger.log(log);

	}

	@Transactional
	private void accountSoldeSetter(Account source, Account destination, Double amount) {
		source.setSolde(source.getSolde() - amount);
		destination.setSolde(destination.getSolde() + amount);
		this.accountRepository.save(source);
		this.accountRepository.save(destination);
	}
}
