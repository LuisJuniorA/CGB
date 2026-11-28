package cgb.transfert.Entity;

import java.io.Serializable;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(uniqueConstraints = { @UniqueConstraint(columnNames = { "account_id", "customer_id" }) })
public class RecipientAccount {
	
	@EmbeddedId
    private RecipientAccountId recipientAccountId;

	public RecipientAccount() {
		this.recipientAccountId = new RecipientAccountId();
	}
	
	public Account getAccount() {
		return recipientAccountId.getAccount();
	}

	public void setAccount(Account account) {
		this.recipientAccountId.setAccount(account);
	}

	public Customer getCustomer() {
		return recipientAccountId.getCustomer();
	}

	public void setCustomer(Customer customer) {
		this.recipientAccountId.setCustomer(customer);
	}
	
}

@Embeddable
class RecipientAccountId implements Serializable {

	@ManyToOne
	@JoinColumn(name = "account_id", nullable = false)
	private Account account;
	
	@ManyToOne
	@JoinColumn(name = "customer_id", nullable = false)
	private Customer customer;

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
}