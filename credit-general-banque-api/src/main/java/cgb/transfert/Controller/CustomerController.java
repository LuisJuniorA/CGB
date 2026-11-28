package cgb.transfert.Controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cgb.transfert.Entity.Customer;
import cgb.transfert.Repository.UserRepository;
import cgb.transfert.Service.CustomerService;
import cgb.transfert.Service.RecipientAccountService;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

	private final CustomerService customerService;
	private final RecipientAccountService recipientAccountService;
	private final UserRepository userRepository;
	@Autowired
	public CustomerController(CustomerService customerService, RecipientAccountService recipientAccountService, UserRepository userRepository) {
		this.customerService = customerService;
		this.recipientAccountService = recipientAccountService;
		this.userRepository = userRepository;
	}

	@GetMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN') or @accessControl.isUserOfCustomer(authentication, #id)")
	public ResponseEntity<Customer> getCustomer(@PathVariable Long id) {
		return customerService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	@PutMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN') or hasRole('COMPTABLE') and @accessControl.isUserOfCustomer(authentication, #id)")
	public ResponseEntity<Customer> updateCustomer(@PathVariable Long id, @RequestBody Customer customer) {
		if (!customerService.findById(id).isPresent()) {
			return ResponseEntity.notFound().build();
		}
		customer.setId(id);
		return ResponseEntity.ok(customerService.save(customer));
	}

	@PostMapping("/")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
		return ResponseEntity.ok(customerService.save(customer));
	}

	@PostMapping("/recipients")
	@PreAuthorize("hasRole('ADMIN') or hasRole('COMPTABLE')")
	public ResponseEntity<?> getRecipients(Principal principal) {
		Customer customer = userRepository.findByUsername(principal.getName()).get().getCustomer();
		return ResponseEntity.ok(recipientAccountService.getAccountByCustomer(customer));
	}
}
