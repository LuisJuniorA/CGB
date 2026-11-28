package cgb.transfert.Service;

import cgb.transfert.Dto.LogDTO;
import cgb.transfert.Entity.Customer;
import cgb.transfert.Entity.Action.Type;
import cgb.transfert.Repository.CustomerRepository;
import cgb.transfert.Utils.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
	private final Logger logger;

	@Autowired
	public CustomerService(CustomerRepository customerRepository, Logger logger) {
		this.customerRepository = customerRepository;
		this.logger = logger;
	}

    public Optional<Customer> findById(Long id) {
    	logger.log(new LogDTO(Type.READ, "Accessing", "CUSTOMER", String.valueOf(id)));
        return customerRepository.findById(id);
    }

	public Customer save(Customer customer) {
		logger.log(new LogDTO(Type.CREATE, "Creating", "CUSTOMER", String.valueOf(customer.getId())));
        return customerRepository.save(customer);
    }

    public Iterable<Customer> findAll() {
    	logger.log(new LogDTO(Type.READ, "Accessing", "CUSTOMER", String.valueOf("ALL")));
        return customerRepository.findAll();
    }
}
