package exceptions;

import java.sql.SQLException;

/**
 * Excepcion para controlar el error producido al generar los ficheros adjuntos de las respuestas recibidas
 * @author DARS
 *
 */
public class RdhiGenerateAttachmentException  extends Exception {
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
    public RdhiGenerateAttachmentException(){
    	fillInStackTrace();
    }

    public RdhiGenerateAttachmentException(String s) {
        super(s);
        fillInStackTrace();
    }

    /**
     * Constructor con texto y excepci&oacute;n.
     * @param s Texto de la excepci&oacute;n.
     * @param exception Error al crear la excepci&oacute;n.
     */
    public RdhiGenerateAttachmentException(String s, Exception exception) {
        //this( (s + exception) );
    	this(s);
        mException = exception;
    }

    @Override
	public String getMessage() {

		String msg = super.getMessage();

		if(mException!=null){
			//Procesamos el mensaje a mostrar en caso que RdhiException "encapsule una SQLException" -> Procesamos errores MySQL
    		if(mException.getClass().isInstance(new SQLException() )){
    			SQLException e = (SQLException)mException;
    			int errorCode = e.getErrorCode();
    			switch (errorCode) {
				case 1062:
					msg+=" No se pueden insertar registros Duplicados.";
					break;
				case 1040:
					msg+=" Se ha superado el maximo de Conexiones.";
					break;
				case 1451:
					msg+=" Hay tablas que hacen referencias a este Registro no puede ser Eliminado. Pongase en contacto con el Administrador";
				default:
					break;
				}
    		}else if(mException.getClass().isInstance(this)){
    			msg+=" - "+mException.getMessage();
    		}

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
