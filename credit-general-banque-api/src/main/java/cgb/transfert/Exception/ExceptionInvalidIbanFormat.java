package cgb.transfert.Exception;

public class ExceptionInvalidIbanFormat extends ExceptionInvalidIBAN{

	private static final long serialVersionUID = 1L;
	
	public ExceptionInvalidIbanFormat(String text) {
		super("Invalid Format : " + text);
	}
	
	public ExceptionInvalidIbanFormat() {
		this("");
	}
}
