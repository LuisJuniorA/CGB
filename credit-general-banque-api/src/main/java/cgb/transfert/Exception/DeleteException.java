package cgb.transfert.Exception;

public class DeleteException extends TranferException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public enum FailureType {OBJECTNOTFOUND, REMOVALIMPOSSIBLE};
	
	public DeleteException(FailureType f) {
		// TODO Auto-generated constructor stub
		super(f.name());
	}
	
	
}
