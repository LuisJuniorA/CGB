package cgb.transfert.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cgb.transfert.Entity.Log;

public interface LogRepository extends JpaRepository<Log, Long>{
	
}
