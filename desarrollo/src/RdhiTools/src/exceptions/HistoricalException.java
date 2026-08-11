package exceptions;

public class HistoricalException extends Exception{
	
	private static final long serialVersionUID = 7718828512143293558L;
	
	private static final String defaultMessage = "Error al operar con el historico"; 
	
	public HistoricalException() {
		super(defaultMessage);
	}

	public HistoricalException(String message, Throwable cause) {
		super(message, cause);
	}

	public HistoricalException(String message) {
		super(message);
	}

	public HistoricalException(Throwable cause) {
		super(cause);		
	}
}
