package cgb.transfert.Dto;

public class VirementDTO {
	private Long id;
//	private AccountDTO sourceAccount;
	private AccountDTO destinationAccount;
	private Double amount;
	private String description;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
//	public AccountDTO getSourceAccount() {
//		return sourceAccount;
//	}
//	public void setSourceAccount(AccountDTO sourceAccount) {
//		this.sourceAccount = sourceAccount;
//	}
	public AccountDTO getDestinationAccount() {
		return destinationAccount;
	}
	public void setDestinationAccount(AccountDTO destinationAccount) {
		this.destinationAccount = destinationAccount;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
}
