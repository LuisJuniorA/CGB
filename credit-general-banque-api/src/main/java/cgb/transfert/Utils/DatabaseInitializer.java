package cgb.transfert.Utils;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import cgb.transfert.Entity.Account;
import cgb.transfert.Entity.Action;
import cgb.transfert.Entity.Customer;
import cgb.transfert.Entity.RecipientAccount;
import cgb.transfert.Entity.Role;
import cgb.transfert.Entity.User;
import cgb.transfert.Service.AccountService;
import cgb.transfert.Service.ActionService;
import cgb.transfert.Service.CustomerService;
import cgb.transfert.Service.MyUserDetailsService;
import cgb.transfert.Service.RecipientAccountService;
import jakarta.annotation.PostConstruct;

@Component
public class DatabaseInitializer {

	private static String[] accountNumbers = { "AD1200012030200359100100", "FR7630006000011234567890189",
			"DE75512108001245126199", "GB33BUKB20201555555555" };
	private static Double[] accountSolde = { 356.0, 728.0, 492.0, 883.0 };

	private final AccountService accountService;
	private final ActionService actionService;
	private final MyUserDetailsService myUserDetailsService;
	private final CustomerService customerService;
	private final RecipientAccountService recipientAccountService;

	@Autowired
	public DatabaseInitializer(AccountService accountService, ActionService actionService,
			MyUserDetailsService myUserDetailsService, CustomerService customerService,
			RecipientAccountService recipientAccountService) {
		this.accountService = accountService;
		this.actionService = actionService;
		this.myUserDetailsService = myUserDetailsService;
		this.customerService = customerService;
		this.recipientAccountService = recipientAccountService;
	}

	@PostConstruct
	public void init() throws Exception {
		// Vérifiez si la base de données est vide avant d'insérer des données
		if (accountService.countAccountInDatabase() == 0) {
			insertActionType();
			insertSampleData(accountService);
			insertCustomer(customerService, accountService);
			insertRecipientAccount(recipientAccountService, customerService, accountService);
			initUser(myUserDetailsService, customerService);
		}
	}

	private static void insertSampleData(AccountService accountService) throws Exception {
		Account account = new Account();
		for (int i = 0; i < accountNumbers.length && i < accountSolde.length; i++) {
			account.setAccountNumber(accountNumbers[i]);
			account.setSolde(accountSolde[i]);
			accountService.createAccount(account);
		}
	}

	private void insertActionType() {
		Action.Type[] types = Action.Type.values();
		for (int i = 0; i < types.length; i++) {
			Action action = new Action();
			action.setType(types[i].toString());
			actionService.createAction(action);
		}
	}

	public static void insertCustomer(CustomerService customerService, AccountService accountService) {
		Customer c1 = new Customer();
		c1.setLei("5493001KJTIIGC8Y1R12");
		c1.setName("DynalCorp");
		ArrayList<Account> accounts1 = new ArrayList<>();
		accounts1.add(accountService.findAccountById("AD1200012030200359100100").get());
		c1.setAccounts(accounts1);

		Customer c2 = new Customer();
		c2.setLei("213800D1EI4B9WTWWD28");
		c2.setName("JungersCorp");
		ArrayList<Account> accounts2 = new ArrayList<>();
		accounts2.add(accountService.findAccountById("FR7630006000011234567890189").get());
		c2.setAccounts(accounts2);

		Customer c3 = new Customer();
		c3.setLei("724500XXXQH1CU1K9C32");
		c3.setName("BartesianoCorp");
		ArrayList<Account> accounts3 = new ArrayList<>();
		accounts3.add(accountService.findAccountById("DE75512108001245126199").get());
		c3.setAccounts(accounts3);

		Customer c4 = new Customer();
		c4.setLei("635400IXXJK2XW6FQO15");
		c4.setName("GOATCorp");
		ArrayList<Account> accounts4 = new ArrayList<>();
		accounts4.add(accountService.findAccountById("GB33BUKB20201555555555").get());
		c4.setAccounts(accounts4);

		Customer c5 = new Customer();
		c5.setLei("851WYGNLUQLFZBSYGB56");
		c5.setName("TestCorp");
		ArrayList<Account> accounts5 = new ArrayList<>();
		accounts5.add(accountService.findAccountById("GB33BUKB20201555555555").get());
		c5.setAccounts(accounts5);

		customerService.save(c1);
		customerService.save(c2);
		customerService.save(c3);
		customerService.save(c4);
		customerService.save(c5);
	}

	public static void insertRecipientAccount(RecipientAccountService ras, CustomerService cs, AccountService ac) {
		RecipientAccount ra1 = new RecipientAccount();
		ra1.setCustomer(cs.findById(1L).get());
		ra1.setAccount(ac.findAccountById("GB33BUKB20201555555555").get());

		RecipientAccount ra2 = new RecipientAccount();
		ra2.setCustomer(cs.findById(2L).get());
		ra2.setAccount(ac.findAccountById("FR7630006000011234567890189").get());

		RecipientAccount ra3 = new RecipientAccount();
		ra3.setCustomer(cs.findById(3L).get());
		ra3.setAccount(ac.findAccountById("AD1200012030200359100100").get());

		ras.createRecipientAccount(ra1);
		ras.createRecipientAccount(ra2);
		ras.createRecipientAccount(ra3);
	}

	public static void initUser(MyUserDetailsService us, CustomerService cs) {
		User u1 = new User();
		u1.setUsername("Hubble");
		u1.setPassword("password");
		u1.setRole(Role.ADMIN);
		u1.setCustomer(cs.findById(1L).get());

		User u2 = new User();
		u2.setUsername("user");
		u2.setPassword("password");
		u2.setRole(Role.USER);
		u2.setCustomer(cs.findById(1L).get());

		User u3 = new User();
		u3.setUsername("root");
		u3.setPassword("root");
		u3.setRole(Role.ADMIN);
		u3.setCustomer(cs.findById(2L).get());

		User u4 = new User();
		u4.setUsername("comptable");
		u4.setPassword("password");
		u4.setRole(Role.COMPTABLE);
		u4.setCustomer(cs.findById(3L).get());

		us.registerUser(u1);
		us.registerUser(u2);
		us.registerUser(u3);
		us.registerUser(u4);
	}

}
