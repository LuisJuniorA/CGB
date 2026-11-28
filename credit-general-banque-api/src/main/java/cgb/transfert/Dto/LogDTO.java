package cgb.transfert.Dto;

import cgb.transfert.Entity.Action;

public class LogDTO {
	private Action.Type action;
	private String description;
	private String entity;
	private String reference;

	public LogDTO(Action.Type action, String description, String entity, String reference) {
		this.action = action;
		this.description = description;
		this.entity = entity;
		this.reference = reference;
	}

	public Action.Type getAction() {
		return action;
	}

	public void setAction(Action.Type action) {
		this.action = action;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getEntity() {
		return entity;
	}

	public void setEntity(String entity) {
		this.entity = entity;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}
}
