package cgb.transfert.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cgb.transfert.Dto.LogDTO;
import cgb.transfert.Entity.Account;
import cgb.transfert.Entity.Transfer;
import cgb.transfert.Entity.Action.Type;
import cgb.transfert.Exception.DeleteException;
import cgb.transfert.Exception.TranferException;
import cgb.transfert.Exception.DeleteException.FailureType;
import cgb.transfert.Repository.AccountRepository;
import cgb.transfert.Repository.TransferRepository;
import cgb.transfert.Utils.Logger;
import jakarta.transaction.Transactional;

import java.time.LocalDate;

@Service
public class TransferService {

	private AccountRepository accountRepository;
	private TransferRepository transferRepository;
	private Logger logger;

	@Autowired
	public TransferService(AccountRepository accountRepository, TransferRepository transferRepository, Logger logger) {
		this.accountRepository = accountRepository;
		this.transferRepository = transferRepository;
		this.logger = logger;
	}

	@Transactional
	public Transfer createTransfer(String sourceAccountNumber, String destinationAccountNumber, Double amount,
			LocalDate transferDate, String description) {
		Account sourceAccount = accountRepository.findById(sourceAccountNumber)
				.orElseThrow(() -> new RuntimeException("Source account not found"));
		Account destinationAccount = accountRepository.findById(destinationAccountNumber)
				.orElseThrow(() -> new RuntimeException("Destination account not found"));

		if (sourceAccount.equals(destinationAccount)) {
			throw new RuntimeException("Source and Destination accounts are identicals");
		}
		if (amount < 0) {
			throw new RuntimeException("Amount value is not a positive number");
		}
		/* Pas de découvert autorisé */
		if (sourceAccount.getSolde().compareTo(amount) < 0) {
			throw new RuntimeException("Insufficient funds");
		} else {

			sourceAccount.setSolde(sourceAccount.getSolde() - (amount));
			destinationAccount.setSolde(destinationAccount.getSolde() + (amount));

			accountRepository.save(sourceAccount);
			accountRepository.save(destinationAccount);

			Transfer transfer = new Transfer();
			transfer.setSourceAccountNumber(sourceAccountNumber);
			transfer.setDestinationAccountNumber(destinationAccountNumber);
			transfer.setAmount(amount);
			transfer.setTransferDate(transferDate);
			transfer.setDescription(description);
			logger.log(new LogDTO(Type.CREATE, "Successing creating a transfert", "TRANSFERT", String.valueOf(transfer.getId())));
			return transferRepository.save(transfer);
		}
	}

	public Transfer getTransfer(Long id) {
		logger.log(new LogDTO(Type.READ, "Accessing", "TRANSFERT", String.valueOf(id)));
		return transferRepository.findById(id).orElse(null);
	}

	public void deleteTransfer(Long id) throws TranferException {
		if (transferRepository.findById(id).isPresent()) {
			logger.log(new LogDTO(Type.DELETE, "Deleting a transfert", "TRANSFERT", String.valueOf(id)));
			transferRepository.deleteById(id);
		} else {
			throw new DeleteException(FailureType.OBJECTNOTFOUND);
		}
	}
}
