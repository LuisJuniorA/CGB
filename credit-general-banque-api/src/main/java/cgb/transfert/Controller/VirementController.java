package cgb.transfert.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cgb.transfert.Entity.Virement;
import cgb.transfert.Service.VirementService;

@RestController
@RequestMapping("/api/virement")
public class VirementController {

	private final VirementService virementService;

	@Autowired
	public VirementController(VirementService virementService) {
		this.virementService = virementService;
	}

	@GetMapping("/{id}")
	 @PreAuthorize("hasRole('ADMIN') or ((hasRole('COMPTABLE') or hasRole('USER')) and @accessControl.isVirementOfCustomer(authentication, #id))")
	public Virement getVirementById(@PathVariable Long id) {
		return virementService.getVirement(id);
	}
}
