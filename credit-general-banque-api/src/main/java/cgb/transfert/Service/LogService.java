package cgb.transfert.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cgb.transfert.Entity.Log;
import cgb.transfert.Repository.LogRepository;

@Service
public class LogService {
	private final LogRepository logRepository;

	@Autowired
	public LogService(LogRepository logRepository) {
		this.logRepository = logRepository;
	}
	
	public Log getLog(Long id) {
		return this.logRepository.findById(id).orElseThrow();

	}
	public Log createLog(Log log) {
		return logRepository.save(log);
	}
}
