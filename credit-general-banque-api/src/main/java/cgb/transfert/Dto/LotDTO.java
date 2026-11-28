package cgb.transfert.Dto;

import java.util.List;

public class LotDTO {
	private Long id;
	private String reference;
	private String account;
	private List<VirementDTO> virements;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public List<VirementDTO> getVirements() {
		return virements;
	}

	public void setVirements(List<VirementDTO> virements) {
		this.virements = virements;
	}

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}
}
