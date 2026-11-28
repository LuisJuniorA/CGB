package cgb.transfert.Exception;


public class ExceptionInvalidUnCheckableIban extends ExceptionInvalidIBAN{

	private static final long serialVersionUID = 1L;
	
	public ExceptionInvalidUnCheckableIban(String text) {
		super("Uncheckable : " + text);
	}
	
	public ExceptionInvalidUnCheckableIban() {
		this("");
	}
}
