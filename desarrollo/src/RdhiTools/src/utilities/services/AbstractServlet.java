package utilities.services;

/**
 *
 *
 */

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.fileupload.FileItem;
import org.apache.logging.log4j.ThreadContext;

import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.Utiles;


/**
 * Esta es una clase abstracta que agrupa el comportamiento que han de tener los servlets que serán utilizados en la aplicación.
 */
public abstract class AbstractServlet extends HttpServlet {

	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
	public static final String isoEnc = "iso-8859-1";
	//public static final String defaulEnc = "ISO-8859-1";
	public static final String utfEnc = "UTF-8";
	public static String encoding = utfEnc; //Por defecto este sera el encoding usado

	public String getEncoding() {
		return encoding;
	}

	public static synchronized void setEncoding(String enc) {
		encoding = enc;
	}

	/**
	 * Métodos para manejar cómodamente los request de fileUpload
	 */
	public String getString(List items, int indice){
        FileItem aux = (FileItem)items.get(indice);
        String ret=new String();
        try{

        	//24-04-2008, en el servidor de hostalia tengo que poner esto para que pille bien las ñ y demás
        	//ret = new String(aux.get(), defaulEnc);

        	ret = new String(aux.get(), utfEnc);
        }catch (Exception e) {}
        return ret;
	}
	
	public void imprimirPDF(HttpServletResponse res, byte []bytes)  throws IOException{
		res.setContentType("application/pdf");
		res.setContentLength(bytes.length);
		ServletOutputStream outputStream = null;
		try {
			outputStream = res.getOutputStream();
			outputStream.write(bytes, 0, bytes.length);
			outputStream.flush();
		}catch(IOException e) {
			throw e;
		}finally {
			if(outputStream != null) {
				outputStream.close();
			}
		}
    }

	public int getInt(List items, int indice){
        return Utiles.parseInt(getString(items, indice), 0);
	}

	public void returnUTF(HttpServletResponse res, int numero){
		returnUTF(res, Integer.toString(numero));
	}

	public void returnUTF(HttpServletResponse res, String cadena){
		try{
			res.setContentType("text/html;charset=UTF-8");
			//res.setCharacterEncoding(utfEnc);
			res.getWriter().write(cadena);
		}catch (Exception e) {
			errorLog("Error al devolver response -- "+e,e);
		}
	}

	public void returnUTF(HttpServletResponse res, String cadena, boolean parseHtml){
		if(parseHtml)
			cadena=Utiles.textToHtml(cadena);
		returnUTF(res, cadena);
	}
	
	public void returnPDF(HttpServletResponse res,byte[] pdfContent) throws IOException{
		ServletOutputStream outputStream = null;
		
		try{
			
			res.reset();
			
			res.setContentType("application/pdf");
			res.setHeader("Content-Disposition", "inline;");
			res.setContentLength(pdfContent.length);
			
			outputStream = res.getOutputStream();
			
			outputStream.write(pdfContent);
		}catch (Exception e) {
			errorLog("Error al devolver response -- "+e.getMessage(),e);
		}
		finally{
			if(outputStream != null){
				try {
					outputStream.flush();
					outputStream.close();
				} catch (IOException e) {
					errorLog("Excepcion "+e.getClass().getName()+" en clase AbstractServlet: "+e.getMessage(),e);
					throw e;
				}			
			}
		}
	}

    /**
	 * Este método es el encargado de manejar las peticiones que llegan al servlet mediante el método GET.
	 * @param req  Representa la petición que se efectua al servlet.
	 * @param res  Representa la respuesta que el servlet ofrecerá ante una petición determinada.
	 * @return void
	 * @exception IOException
	 */
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
		doPost( req, res);
	}
	/**
	 * Este método es el encargado de manejar las peticiones que llegan al servlet mediante el método POST.
	 * @param HttpServletRequest  Representa la petición que se efectua al servlet.
	 * @param HttpServletResponse  Representa la respuesta que el servlet ofrecerá ante una petición determinada.
	 * @return void
	 * @exception IOException
	 */
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{

		try{
			infoLog("Procedemos a comprobar el usuario conectado");
			//usuario = RecordarUsuarioServlet.recordarUsuario(req);
		    //Guardamos la ip conectada en la sesion
		    String host = (String)Utiles.getSessionAttribute(req, "host");
		    if(host==null)
		    	Utiles.setSessionAttribute(req, "host", req.getRemoteHost());

		    Utiles.getListParameter(req);
		    
		    String usi = (String) String.valueOf(Utiles.getSessionAttribute(req, "userId"));
			if(usi==null){
				usi="--";
			}
			
		    ThreadContext.put("USERID", usi);
		    
		    String usn = (String) Utiles.getSessionAttribute(req, "userName");
			if(usn==null){
				usn="--";
			}
			//ThreadContext.put("USERID", Utiles.getSessionAttribute(req));
		    ThreadContext.put("USERNAME", usn);
		    
			delegateToSon(req, res);
		}
		catch (Exception e) 
		{
			UtilesServlet.doRedirectToHome(req, res);
			
			/*errorLog("Error procesando el request -- "+e);
			throw new IOException(e.getMessage());*/
		}
	}

	/**
	 * Método abstracto que será implementado por los servlets que hereden de este y que será el encargado de desarrollar toda la lógica de la aplicación.
	 * @param HttpServletRequest  Representa la petición que se efectua al servlet.
	 * @param HttpServletResponse  Representa la respuesta que el servlet ofrecerá ante una petición determinada.
	 * @return void
	 * @exception IOException
	 */
	abstract protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception;
	/**
	 * Método que manda un mensaje de error mediante una pagina HTML.
     * @return void
     * @param req  Representa la petición que se efectua al servlet.
	 * @param res  Representa la respuesta que el servlet ofrecerá ante una petición determinada.
	 * @exception IOException
	 */

	public void sendMensajeErrorHTML( HttpServletResponse res, String msgError)throws IOException{
		PrintWriter _out;
	    res.setContentType("text/html");
		_out = res.getWriter();
		_out.println("<HTML>");
	    _out.println("<HEAD>");
	    _out.println("<TITLE>ERROR EN LA APLICACION </TITLE>");
	    _out.println("</HEAD>");
	    _out.println("<BODY>");
	    _out.println("ERROR");
	    _out.println("<BR> "+ msgError +" <BR> ");
	    _out.println("</BODY>");
	    _out.println("</HTML>");
	    _out.flush();
	  }

    /**
     * Método que envia un mensaje de error mediante un JSP al que pasamos los parámetros del mensaje
     * @return void
     * @param req Representa la petición que se efectua al servlet.
     * @param res Representa la respuesta que el servlet ofrecerá ante una petición determinada.
     * @param  titulo Titulo que se le dará al mensaje que aparece en el JSP
     * @param msgerror Mensaje que se mostrará en el JSP
     * @param  accionSiguiente Jsp al que ir  despues
     * @param  nombreJSP Nombre del JSP en el que se escribirá el mensaje.
     */
	public void sendMensajeJSP(HttpServletRequest req, HttpServletResponse res,String titulo,String msgError,String nombreJSP,String accionSiguiente)
	{
		//res.setContentType("text/html");
		req.setAttribute("titulo", titulo);
		req.setAttribute("mensaje", msgError);
		req.setAttribute("redirect", accionSiguiente);

		RequestDispatcher _dispatcher;
		_dispatcher = getServletContext().getRequestDispatcher(nombreJSP);
	    try{
	        _dispatcher.forward(req,res);
	    }catch(Exception e){
	        errorLog("Excepcion : "+e,e);
        }
		return;
	}


    /**
     * Método que envia un mensaje de error mediante un JSP al que pasamos los parámetros del mensaje
     * @return void
     * @param req Representa la petición que se efectua al servlet.
     * @param res Representa la respuesta que el servlet ofrecerá ante una petición determinada.
     * @param  titulo Titulo que se le dará al mensaje que aparece en el JSP
     * @param msgerror Mensaje que se mostrará en el JSP
     * @param  accionSiguiente Jsp al que ir  despues
     * @param  nombreJSP Nombre del JSP en el que se escribirá el mensaje.
     */
	public void sendMensajeJSP(HttpServletRequest req, HttpServletResponse res,String titulo,String msgError,String nombreJSP,String accionSiguiente,String nbParametros[],String valorParametros[])
	{
		//res.setContentType("text/html");
		req.setAttribute("titulo", titulo);
		req.setAttribute("mensaje", msgError);
		req.setAttribute("redirect", accionSiguiente);

                if(valorParametros!=null && nbParametros!=null && valorParametros.length==nbParametros.length){
                        req.setAttribute("valorParametros", valorParametros);
                        req.setAttribute("nbParametros", nbParametros);
                }
		RequestDispatcher _dispatcher;
		_dispatcher = getServletContext().getRequestDispatcher(nombreJSP);
	    try{
	        _dispatcher.forward(req,res);
	    }catch(Exception e){
	        errorLog("Excepcion : "+e,e);
        }
		return;
	}

	/**
     * Método que envia el control del flujo de un servlet a un jsp o servlet
     * @return void
     * @param req Representa la petición que se efectua al servlet.
     * @param res Representa la respuesta que el servlet ofrecerá ante una petición determinada.
     * @param  salida servlet o JSP destino que será invocado.
     */

	public void enviarPagina(HttpServletRequest req, HttpServletResponse res,String salida) {
		try{
			RequestDispatcher _dispatcher;
			_dispatcher = getServletContext().getRequestDispatcher(salida);
			req.setCharacterEncoding(encoding);
			res.setContentType("text/html;charset=UTF-8");
			//res.setCharacterEncoding(encoding);
			res.setContentType("text/html; charset="+encoding);


		 	_dispatcher.forward(req, res);
		}catch(Exception e){
			errorLog("AbstractServlet::goTargetForward Ha ocurrido un error al invocar la accion Siguiente " + e,e);
        }
	}

	/**
     * Método que incluye una llamada a un servlet a un JSP.
     * @return void
     * @param req Representa la petición que se efectua al servlet.
     * @param res Representa la respuesta que el servlet ofrecerá ante una petición determinada.
     * @param  salida servlet o JSP destino que será invocado.
     */

	public void incluirPagina(HttpServletRequest req, HttpServletResponse res,String salida) {
		try{
			RequestDispatcher _dispatcher;
			_dispatcher = getServletContext().getRequestDispatcher(salida);
			res.setContentType("text/html;charset=UTF-8");
			//res.setCharacterEncoding(encoding);
			res.setContentType("text/html; charset="+encoding);

		 	_dispatcher.include(req, res);
		}catch (Exception e){
		    errorLog("AbstractServlet::goTargetInclude Ha ocurrido un error al invocar la accion Siguiente " + e,e);
        }
		return;
	}
	
	/**
	 * Método que envía un mensaje informativo de utilidad al fichero de logs
	 * @return void
	 * @param cadena Cadena con el mensaje.
	 *
	 */
	public void auditInfoLog(String cadena) {
		log.auditLog(""+ getServletName() +"-->"+cadena);
	}

	public static synchronized boolean isEmpty(String param){
		if(param==null || param.trim().length()==0)
			return true;
		return false;
	}

	
	/**
	 * Método que envía un mensaje de error al fichero de logs
	 * @return void
	 * @param cadena Cadena con el mensaje.
	 */
	public void auditErrorLog(String cadena) {
		log.auditLog(""+ getServletName() +"-->"+cadena);
	}
	
	public void errorLog(String cadena,Exception e) {
		logError.errorLog(this.getClass(), e.getMessage(), e);
	}
	
	public void infoLog(String cadena) {
	    log.infoLog(""+ getServletName() +" --> "+cadena);
	}
	
	public void infoErrorLog(String cadena) {
	    log.infoErrorLog(""+ getServletName() +" --> "+cadena);
	}
	

}//AbstractServlet
