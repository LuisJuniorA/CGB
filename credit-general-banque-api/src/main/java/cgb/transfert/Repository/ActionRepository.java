package cgb.transfert.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cgb.transfert.Entity.Action;

@Repository
public interface ActionRepository extends JpaRepository<Action, Long>{

}
