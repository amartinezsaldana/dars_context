package exceptions;

/**
 * Excepcion que se generara cuando no se encuentra una propiedad en un archivo de configuracion
 */
@SuppressWarnings("serial")
public class DpNoPropertyFoundException extends Exception{

    private Exception mException = null;


    public Exception getMException() {
		return mException;
	}

	public void setMException(Exception exception) {
		mException = exception;
	}

	/**
     * Contructor con texto a incluir en la excepci&oacute;n.
     * @param s Texto de la excepci&oacute;n.
     */
    public DpNoPropertyFoundException(){
    	fillInStackTrace();
    }

    public DpNoPropertyFoundException(String s) {
        super(s);
        fillInStackTrace();
    }

    /**
     * Constructor con texto y excepci&oacute;n.
     * @param s Texto de la excepci&oacute;n.
     * @param exception Error al crear la excepci&oacute;n.
     */
    public DpNoPropertyFoundException(String s, Exception exception) {
        //this( (s + exception) );
    	this(s);
        mException = exception;
    }

    @Override
    public String getMessage() {

    	String msg = super.getMessage();

    	if(mException!=null){
    		msg+=" - "+mException.getMessage();


    		//msg+="Excepcion SQL";
    	}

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