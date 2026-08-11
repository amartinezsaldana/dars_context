package exceptions;

public class ParamRequestException extends Exception{

    private Exception mException = null;
    private String parametro = null;


    public String getParametro() {
		return parametro;
	}

	public void setParametro(String parametro) {
		this.parametro = parametro;
	}

	/**
     * Contructor con texto a incluir en la excepci&oacute;n.
     * @param s Texto de la excepci&oacute;n.
     */
    public ParamRequestException(){
    	fillInStackTrace();
    }

    public ParamRequestException(String s) {
        super(s);
        fillInStackTrace();
    }

    public ParamRequestException(String s, String parametro) {
        super(s);
        this.parametro=parametro;
        fillInStackTrace();
    }

    /**
     * Constructor con texto y excepci&oacute;n.
     * @param s Texto de la excepci&oacute;n.
     * @param exception Error al crear la excepci&oacute;n.
     */
    public ParamRequestException(String s, Exception exception) {
        this( (s + exception) );
        mException = exception;
    }

    /**
     * Constructor con texto y excepci&oacute;n.
     * @param s Texto de la excepci&oacute;n.
     * @param parametro Parametro que ha producido la excepcion
     * @param exception Error al crear la excepci&oacute;n.
     */
    public ParamRequestException(String s, String parametro, Exception exception) {
        this( (s + exception) );
        this.parametro=parametro;
        mException = exception;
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