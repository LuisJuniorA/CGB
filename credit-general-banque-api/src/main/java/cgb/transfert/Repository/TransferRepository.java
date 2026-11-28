package cgb.transfert.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cgb.transfert.Entity.Transfer;

public interface TransferRepository extends JpaRepository<Transfer, Long> {
}