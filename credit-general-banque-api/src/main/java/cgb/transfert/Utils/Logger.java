package cgb.transfert.Utils;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import cgb.transfert.Dto.LogDTO;
import cgb.transfert.Entity.Log;
import cgb.transfert.Exception.LogException;
import cgb.transfert.Service.ActionService;
import cgb.transfert.Service.LogService;

@Component
public class Logger {

	private final LogService logService;
	private final ActionService actionService; 

	@Autowired
	public Logger(LogService logServiceParam, ActionService actionService) {
		logService = logServiceParam;
		this.actionService = actionService;
	}

	public void log(LogDTO dto) {
		try {

			this.logService.createLog(this.toEntity(dto));
		} catch (LogException e) {
			e.printStackTrace();
		}
	}
	
	public Log toEntity(LogDTO dto) throws LogException {
		try {
			Log log = new Log();
			log.setReference(dto.getReference());
			log.setAction(actionService.getAction(dto.getAction()));
			log.setDescription(dto.getDescription());
			log.setEntity(dto.getEntity());
			log.setDate(LocalDate.now());
			return log;

		} catch (RuntimeException e) {
			throw new LogException(e.getMessage());
		}
	}
}
