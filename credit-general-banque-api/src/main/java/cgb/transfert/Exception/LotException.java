package cgb.transfert.Exception;

public class LotException extends Exception {

	private static final long serialVersionUID = 1L;

	public LotException(String text) {
		super("Invalid Lot : " + text);
	}

}
