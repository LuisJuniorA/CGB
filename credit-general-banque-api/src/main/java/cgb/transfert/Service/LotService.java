package cgb.transfert.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import cgb.transfert.Dto.LogDTO;
import cgb.transfert.Entity.Lot;
import cgb.transfert.Entity.Action.Type;
import cgb.transfert.Exception.LotException;
import cgb.transfert.Repository.LotRepository;
import cgb.transfert.Utils.Logger;

@Service
public class LotService {
	private final LotRepository lotRepository;
	private final Logger logger;

	@Autowired
	public LotService(LotRepository lotRepository, Logger logger) {
		this.lotRepository = lotRepository;
		this.logger = logger;
	}
	
	public Lot getLot(Long id) {
		logger.log(new LogDTO(Type.READ, "Accessing", "LOT", String.valueOf(id)));
		return this.lotRepository.findById(id).orElseThrow();
	}
	
	public Lot getLot(String reference) {
		logger.log(new LogDTO(Type.READ, "Accessing", "LOT", String.valueOf(reference)));
		Lot lot = new Lot();
		lot.setReference(reference);
		return this.lotRepository.findOne(Example.of(lot)).orElseThrow();
	}

	public Lot createLot(Lot lot) throws LotException {
		if (lot.getId() == null || lotRepository.findById(lot.getId()).isEmpty()) {
			logger.log(new LogDTO(Type.CREATE, "Success creating a lot", "LOT", lot.getReference()));
			return lotRepository.save(lot);
		} else {
			logger.log(new LogDTO(Type.CREATE, "The lot already exists", "LOT", lot.getReference()));
			throw new LotException("Le lot existe déjà");
		}
	}
}
