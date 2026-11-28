package cgb.transfert.Exception;

public abstract class ExceptionInvalidIBAN extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ExceptionInvalidIBAN(String message) {
		super(message);
	}
}
