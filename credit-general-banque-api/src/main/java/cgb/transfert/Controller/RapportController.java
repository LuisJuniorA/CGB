package cgb.transfert.Controller;

import java.security.Principal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cgb.transfert.Entity.Account;
import cgb.transfert.Entity.Customer;
import cgb.transfert.Entity.Lot;
import cgb.transfert.Entity.Role;
import cgb.transfert.Entity.User;
import cgb.transfert.Entity.Virement;
import cgb.transfert.Entity.Virement.Etat;
import cgb.transfert.Repository.UserRepository;
import cgb.transfert.Service.AccountService;
import cgb.transfert.Service.LotService;
import cgb.transfert.Service.RecipientAccountService;
import cgb.transfert.Service.VirementService;

@RestController
@RequestMapping("/api/rapport")
public class RapportController {

	public final LotService lotService;
	public final VirementService virementService;
	public final RecipientAccountService recipientAccountService;
	public final UserRepository userRepository;
	public final AccountService accountService;

	@Autowired
	public RapportController(LotService lotService, VirementService virementService,
			RecipientAccountService recipientAccountService, UserRepository userRepository,
			AccountService accountService) {
		this.lotService = lotService;
		this.virementService = virementService;
		this.recipientAccountService = recipientAccountService;
		this.userRepository = userRepository;
		this.accountService = accountService;
	}

	@PostMapping("/date")
	@PreAuthorize("hasRole('ADMIN') or hasRole('COMPTABLE') or hasRole('USER')")
	public ResponseEntity<?> getVirementsByIntervalleDate(@RequestBody LocalDate[] dates, Principal principal) {
		if (dates.length != 2) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("incorrect dates");
		}
		return ResponseEntity.ok(jsonFromVirements(virementService.getVirementsByDates(dates[0], dates[1]), principal));
	}

	@PostMapping("/numLot")
	@PreAuthorize("hasRole('ADMIN') or ((hasRole('COMPTABLE') or hasRole('USER')) and @accessControl.isLotOfCustomer(authentication, #numLot))")
	public ResponseEntity<?> getVirementsByNumLot(@RequestBody Long numLot) {
		Lot lot = lotService.getLot(numLot);
		return ResponseEntity.ok(jsonFromVirements(lot.getVirements()));
	}

	@PostMapping("/numAccount")
	@PreAuthorize("hasRole('ADMIN') or ((hasRole('COMPTABLE') or hasRole('USER')) and @accessControl.isRecipientAccountOfCustomer(authentication, #numAccount))")
	public ResponseEntity<?> getVirementsByNumAccount(@RequestBody String numAccount) {
		Account account = accountService.findAccountById(numAccount).orElse(null);
		if (account == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("incorrect account number");
		} else {
			return ResponseEntity.ok(jsonFromVirements(virementService.getVirementsByAccount(account)));
		}
	}

	private HashMap<String, List<Virement>> jsonFromVirements(List<Virement> virements, Principal principal) {
		List<Virement> virementsSuccess = new ArrayList<Virement>();
		List<Virement> virementsFailure = new ArrayList<Virement>();
		User user = principal == null ? null : userRepository.findByUsername(principal.getName()).get();
		Customer customer = principal == null ? null : user.getCustomer();
		virements.forEach(virement -> {
			if (customer != null && !customer.getAccounts().contains(virement.getSourceAccount())
					&& user.getRole() != Role.ADMIN) {
			} else if (virement.getEtat() == Etat.FAILED) {
				virementsFailure.add(virement);
			} else if (virement.getEtat() == Etat.SUCCESS) {
				virementsSuccess.add(virement);
			}
		});
		HashMap<String, List<Virement>> hmVirements = new HashMap<String, List<Virement>>();
		hmVirements.put("Failure", virementsFailure);
		hmVirements.put("Succes", virementsSuccess);
		return hmVirements;
	}

	private HashMap<String, List<Virement>> jsonFromVirements(List<Virement> virements) {
		return jsonFromVirements(virements, null);
	}
}
