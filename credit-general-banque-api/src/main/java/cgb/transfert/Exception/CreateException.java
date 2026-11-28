package cgb.transfert.Exception;

public class CreateException extends AccountException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public enum FailureType {INVALIDIBAN,IBANALREADYEXIST};
	
	public CreateException(FailureType f) {
		// TODO Auto-generated constructor stub
		super(f.name());
	}
	
	
}
