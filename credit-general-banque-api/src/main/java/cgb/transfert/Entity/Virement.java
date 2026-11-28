package cgb.transfert.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Virement {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@ManyToOne
	@JoinColumn(name = "source_account_id")
	private Account sourceAccount;
	@ManyToOne
	@JoinColumn(name = "destination_account_id")
	private Account destinationAccount;
	private Double amount;
	private LocalDate date;
	private Etat etat;
	private String description;

	public enum Etat {
		FAILED, CANCELED, SUCCESS, INGOING
	};

	// Getters and Setters with lombok
	public Virement() {
		this.etat = Etat.INGOING;
		this.date = LocalDate.now();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Account getSourceAccount() {
		return sourceAccount;
	}

	public void setSourceAccount(Account sourceAccount) {
		if (this.destinationAccount == sourceAccount) {
			// LOG Same account
			this.setEtat(Etat.FAILED);
		}
		this.sourceAccount = sourceAccount;
	}

	public Account getDestinationAccount() {
		return destinationAccount;
	}

	public void setDestinationAccount(Account destinationAccount) {
		if (this.sourceAccount == destinationAccount) {
			// LOG Same account
			this.setEtat(Etat.FAILED);
		}
		this.destinationAccount = destinationAccount;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		if (this.sourceAccount.getSolde() < amount) {
			// LOG Insufficient funds
			this.setEtat(Etat.FAILED);
		}

		if (amount < 0) {
			// LOG Amount value is not a positive number
			this.setEtat(Etat.FAILED);
		}

		this.amount = amount;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public Etat getEtat() {
		return etat;
	}

	public void setEtat(Etat etat) {
		this.etat = etat;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "Virement [id=" + id + ", sourceAccount=" + sourceAccount
				+ ", destinationAccount=" + destinationAccount + ", amount=" + amount + ", date=" + date + ", etat="
				+ etat + ", description=" + description + "]";
	}

}
