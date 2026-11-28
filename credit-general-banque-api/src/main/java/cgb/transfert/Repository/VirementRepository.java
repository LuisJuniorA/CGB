package cgb.transfert.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cgb.transfert.Entity.Account;
import cgb.transfert.Entity.Virement;

@Repository
public interface VirementRepository extends JpaRepository<Virement, Long>{
	
	public List<Virement> findAllByDateBetween(LocalDate start, LocalDate end);
	public List<Virement> findAllByDestinationAccount(Account account);

}
