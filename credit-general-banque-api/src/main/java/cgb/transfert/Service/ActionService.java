package cgb.transfert.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import cgb.transfert.Entity.Action;
import cgb.transfert.Repository.ActionRepository;

@Service
public class ActionService {
	private final ActionRepository actionRepository;

	@Autowired
	public ActionService(ActionRepository actionRepository) {
		this.actionRepository = actionRepository;
	}
	
	public Action getAction(Long id) {
		return this.actionRepository.findById(id).orElseThrow();
	}
	
	public Action getAction(Action.Type type) {
		Action action = new Action();
		action.setType(type.toString());
		return this.actionRepository.findOne(Example.of(action)).orElseThrow();
	}
	
	public Action createAction(Action action) {
		return actionRepository.save(action);
	}
}
