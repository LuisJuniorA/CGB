package cgb.transfert.Controller;

import java.util.HashMap;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cgb.transfert.Dto.LotDTO;
import cgb.transfert.Entity.Lot;
import cgb.transfert.Entity.Virement;
import cgb.transfert.Entity.Virement.Etat;
import cgb.transfert.Exception.LotException;
import cgb.transfert.Service.LotService;
import cgb.transfert.Service.VirementService;
import cgb.transfert.Utils.Mapper;

@RestController
@RequestMapping("/api/lot")
public class LotController {

	private final LotService lotService;
	private final VirementService virementService;
	private final Mapper mapper;

	@Autowired
	public LotController(LotService lotService, VirementService virementService, Mapper mapper) {
		this.lotService = lotService;
		this.virementService = virementService;
		this.mapper = mapper;
	}

	@GetMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN') or @accessControl.isLotOfCustomer(authentication, #id)")
	public ResponseEntity<?> getLotById(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(lotService.getLot(id));
		} catch (NoSuchElementException e) {
			TransferResponse errorResponse = new TransferResponse("FAILURE", e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
		}
	}
	
	@PostMapping
	@PreAuthorize("hasRole('ADMIN') or hasRole('COMPTABLE') and @accessControl.isAccountOfCustomer(authentication, #lotDto.account)")
	public ResponseEntity<?> createLot(@RequestBody LotDTO lotDto) {
		try {
			return ResponseEntity.ok(lotService.createLot(mapper.dtoToLot(lotDto)));
		} catch (LotException e) {
			TransferResponse errorResponse = new TransferResponse("FAILURE", e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
		}
	}

	@GetMapping("/execute/{id}")
	@PreAuthorize("hasRole('ADMIN') or hasRole('COMPTABLE') and @accessControl.isLotOfCustomer(authentication, #id)")
	public ResponseEntity<?> executeLot(@PathVariable Long id) {
		try {
			Lot lot = lotService.getLot(id);
			for (Virement virement : lot.getVirements()) {
				virementService.execute(virement);
			}
			HashMap<String, Object> hm = new HashMap<String, Object>();
			hm.put("numLot", lot.getId());
			hm.put("dateLancement", lot.getDate());
			hm.put("message", "Traitement Lancé");
			hm.put("etat", lot.getEtat());
			return ResponseEntity.ok(hm);
		} catch (RuntimeException e) {
			TransferResponse errorResponse = new TransferResponse("FAILURE", e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
		}
	}

	@GetMapping("/rejouer/{id}")
	@PreAuthorize("hasRole('ADMIN') or hasRole('COMPTABLE') and @accessControl.isLotOfCustomer(authentication, #id)")
	public ResponseEntity<?> reexecute(@PathVariable Long id) {
		try {
			Lot lot = lotService.getLot(id);
			for (Virement virement : lot.getVirements()) {
				if (virement.getEtat() == Etat.FAILED) {
					virementService.execute(virement);
				}
			}
			return ResponseEntity.ok("Le lot a bien été rejoué");
		} catch (NoSuchElementException e) {
			TransferResponse errorResponse = new TransferResponse("FAILURE", e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
		} catch (RuntimeException e) {
			TransferResponse errorResponse = new TransferResponse("FAILURE", e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
		}
	}
}
