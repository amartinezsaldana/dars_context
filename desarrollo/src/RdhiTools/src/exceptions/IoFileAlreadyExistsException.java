package exceptions;

import java.io.IOException;

@SuppressWarnings("serial")
public class IoFileAlreadyExistsException extends IOException {
	private IOException mException = null;


    public Exception getMException() {
		return mException;
	}

	public void setMException(IOException exception) {
		mException = exception;
	}

	/**
     * Contructor con texto a incluir en la excepci&oacute;n.
     * @param s Texto de la excepci&oacute;n.
     */
    public IoFileAlreadyExistsException(){
    	fillInStackTrace();
    }

    public IoFileAlreadyExistsException(String s) {
        super(s);
        fillInStackTrace();
    }

    /**
     * Constructor con texto y excepci&oacute;n.
     * @param s Texto de la excepci&oacute;n.
     * @param exception Error al crear la excepci&oacute;n.
     */
    public IoFileAlreadyExistsException(String s, IOException exception) {
        //this( (s + exception) );
    	this(s);
        mException = exception;
    }

    @Override
	public String getMessage() {

		String msg = super.getMessage();

		msg+=" El fichero ya existe";

    	return msg;
	}

	/**
     * Imprime la traza de la excepci&oacute;n.
     */
    public void printStackTrace() {
        if(mException != null)
            mException.printStackTrace();
        else
            super.printStackTrace();
    }
}
