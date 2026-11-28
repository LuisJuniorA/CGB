package cgb.transfert.Repository;

import cgb.transfert.Entity.Customer;
import cgb.transfert.Entity.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface CustomerRepository extends JpaRepository<Customer, Long> {
}