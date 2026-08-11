package exceptions;

public class AuditException extends Exception{
	
	private static final long serialVersionUID = 1L;
	
	private static final String defaultMessage = "Error al operar con la auditoria"; 
	
	public AuditException() {
		super(defaultMessage);
	}

	public AuditException(String message, Throwable cause) {
		super(message, cause);
	}

	public AuditException(String message) {
		super(message);
	}

	public AuditException(Throwable cause) {
		super(cause);		
	}
}
