// --- REPOSITORY ---
package cgb.transfert.Repository;

import cgb.transfert.Entity.Customer;
import cgb.transfert.Entity.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
