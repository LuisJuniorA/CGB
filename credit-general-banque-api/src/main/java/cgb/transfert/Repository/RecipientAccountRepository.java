package cgb.transfert.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cgb.transfert.Entity.RecipientAccount;

@Repository
public interface RecipientAccountRepository extends JpaRepository<RecipientAccount,Long>{

}
