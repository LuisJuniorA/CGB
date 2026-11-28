package cgb.transfert.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cgb.transfert.Entity.Account;

public interface AccountRepository extends JpaRepository<Account, String> {
}

