package cgb.transfert.Utils;

import java.time.LocalDate;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import cgb.transfert.Dto.AccountDTO;
import cgb.transfert.Dto.VirementDTO;
import cgb.transfert.Dto.LotDTO;
import cgb.transfert.Entity.Account;
import cgb.transfert.Entity.Lot;
import cgb.transfert.Entity.Virement;
import cgb.transfert.Exception.LotException;
import cgb.transfert.Service.AccountService;

@Component
public class Mapper {

	private final AccountService accountService;
	

	@Autowired
	public Mapper(AccountService accountService) {
		this.accountService = accountService;
	}

	public Account dtoToAccount(AccountDTO dto) {
		return accountService.findAccountById(dto.getAccountNumber()).orElseThrow();
	}

	public Virement dtoToVirement(VirementDTO dto, String account) throws LotException {
		try {
			Virement virement = new Virement();
			virement.setId(null);
			virement.setDate(LocalDate.now());
			virement.setDescription(dto.getDescription());
			virement.setEtat(Virement.Etat.INGOING);
			virement.setSourceAccount(accountService.findAccountById(account).get());
			virement.setDestinationAccount(dtoToAccount(dto.getDestinationAccount()));
			virement.setAmount(dto.getAmount());
			return virement;
		} catch (RuntimeException e) {
			throw new LotException("VirementException : " + e.getMessage());
		}
	}

	public Lot dtoToLot(LotDTO dto) throws LotException {
		try {
			Lot lot = new Lot();
			lot.setId(dto.getId());
			lot.setReference(dto.getReference());
			lot.setEtat(Lot.Etat.ENCOURS);
			lot.setDate(LocalDate.now());
			lot.setVirements(new ArrayList<Virement>());
			lot.setSourceAccount(accountService.findAccountById(dto.getAccount()).get());
			for (VirementDTO virement : dto.getVirements()) {
				lot.getVirements().add(dtoToVirement(virement, dto.getAccount()));
			}
			return lot;
		} catch (RuntimeException e) {
			throw new LotException("VirementException : " + e.getMessage());
		}
	}
	
	

}
