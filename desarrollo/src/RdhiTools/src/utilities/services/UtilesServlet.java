package utilities.services;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Formatter;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.constants.Constants;

public class UtilesServlet
{
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	//Constantes para los atributos de los usuarios del AD
	public static final String NAME = "name";
	public static final String SAM_ACCOUNT_NAME = "sAMAccountName";
	public static final String CN = "cn";

	//Constantes para los tipos de items del MITO
	public static final String TEL_FIJO = "PHONE";
	public static final String TEL_MOVIL = "MOBILE";
	public static final String FAX = "FAX";
	public static final String MMS = "MMS";
	public static final String VIDEOLLAMADA = "VCALL";
	public static final String SMS = "SMS";
	public static final String E_SMS = "ESMS";
	public static final String COMUN_IP = "CAP";
	public static final String EMAIL = "EML";
	public static final String EMAIL_ADJUNTO = "EMLATT";
	public static final String SEGUIMIENTO = "TRACK";
	public static final String DATOS_GENER = "DATA";
	public static final String TIPO_DESCONOCIDO = "UNKDATA";
	public static final String VOZ = "VOICE";
	public static final String SPEECH = "SPEECH";
	public static final String TIEMPO_REAL = "RLTIME";

	//Constantes para los estados de las llamadas del MITO
	public static final String ADQUIRIDO = "ACQ";
	public static final String ESCUCHADO = "LSN";
	public static final String COMPROBADO = "CHK";
	public static final String TRANSCRITO_PARC = "PTRC";
	public static final String TRANSCRITO = "TRC";
	public static final String LEIDO = "READ";
	public static final String VISTO = "VIEWED";

	//Constantes para el valor de RELEVANCE y TRANSCRIPTION
	public static final String RELEVANCE_VALUE_1 = "Importancia Baja";
	public static final String RELEVANCE_VALUE_4 = "Importante";
	public static final String RELEVANCE_VALUE_7 = "Muy Importante";

	public static final String TRANSCRIPTION_VALUE_10 = "Para Ser Traducido";
	public static final String TRANSCRIPTION_VALUE_13 = "Parcialmente Traducido";
	public static final String TRANSCRIPTION_VALUE_16 = "Traducido";

	//Constantes para los informes
	public static final String ORGANIZATION = "organization";
	public static final String FORMAT_NAME = ".jpg";


	//Constantes para mensajes de error
	public static final String ENTRADA_DUPLICADA = "Ya existe una entrada con ese nombre o descripción.";
	//Constantes para tratamiento de Targets
	public static final String ENDPOINT_EN_USO = "El puerto seleccionado ya está en uso.";
	public static final String TARGET_ACTIVO_ERROR = "No se pueden borrar targets activos. Por favor, deshabilite este Target.";
	public static final String TARGET_NO_EXISTE = "El Target seleccionado no Existe o todavía no está activado.";

	//Constantes para tratamiento de LemfGroups
	public static final String PARENT_LEMF_GROUP_NAME = "superusers";
	public static final String BLANK_PARAM = "";
	public static final String LEMF_CODE = "WEB_SEVICE_LEMF_GROUP";
	public static final String NO_EXISTE_CARD = "El LemfGroupODB seleccionado no Existe.";

	public static final String BOOKMARKS_TEMPLATE = "BOOKMARKS_TEMPLATE";
	public static final String ENABLE_PIN = "ENABLE_PIN";
	public static final String IRI_TEMPLATE = "IRI_TEMPLATE";
	public static final String JOURNAL_IRI_TEMPLATE = "JOURNAL_IRI_TEMPLATE";
	public static final String FAX_TEMPLATE = "FAX_TEMPLATE";
	public static final String FAXES_TEMPLATE = "FAXES_TEMPLATE";
	public static final String MERGED_JOURNAL_IRI_TEMPLATE = "MERGED_JOURNAL_IRI_TEMPLATE";
	public static final String MERGED_JOURNAL_TEMPLATE = "MERGED_JOURNAL_TEMPLATE";
	public static final String MERGED_TRANSCRIPTIONS_TEMPLATE = "MERGED_TRANSCRIPTIONS_TEMPLATE";
	public static final String BY_DATE_JOURNAL_TEMPLATE = "BY_DATE_JOURNAL_TEMPLATE";
	public static final String N_MAX_ROWS_TARCH = "N_MAX_ROWS_TARCH";
	public static final String SUMMARY_TEMPLATE = "SUMMARY_TEMPLATE";
	public static final String TRANSCRIPTIONS_TEMPLATE = "TRANSCRIPTIONS_TEMPLATE";
	public static final String TRANSCRIPTION_TEMPLATE = "TRANSCRIPTION_TEMPLATE";
	public static final String TRANSCRIPTION_TYPE = "TRANSCRIPTION_TYPE";
	public static final String TRANSCRIPTION_USER_FORM = "TRANSCRIPTION_USER_FORM";

	public static final String INSERT = "insert";
	public static final String UPDATE = "update";

	public static final String GRUPO_MITO ="VOZ";
	public static final String GRUPO_IVS ="IP";

	public static final String FIREFOX = "FIREFOX";
	
	// Constantes para los mensajes de las excepciones
	public static final String MITO_UNIQUE_CONSTRAINT = "unique constraint (MITO.PLF_PK) violated";
	
	// Constantes para mensajes de HI1
	public static final String HI1_DRAFT_SAVED = "Borrador HI1 <b>Guardado</b> correctamente.";
	public static final String HI1_REQUEST_SENT = "Solicitud HI1 <b>Enviada</b> correctamente.";
	public static final String HI1_REQUEST_ACCEPTED = "Solicitud HI1 <b>Aceptada</b> correctamente.";
	public static final String HI1_REQUEST_REJECTED = "Solicitud HI1 <b>Rechazada</b> correctamente.";
	public static final String HI1_REQUEST_REMOVED = "Solicitud HI1 <b>Eliminada</b> correctamente.";
	
	// Constantes para menús HI1
	public static final String HI1_MENU_NAME_DRAFT_SAVED = "Borradores";
	public static final String HI1_MENU_NAME_READY_TO_CHECK = "Pendientes de Confirmar";
	public static final String HI1_MENU_NAME_REQUEST_SENT = "Enviadas";
	public static final String HI1_MENU_NAME_REQUEST_ACCEPTED = "Pendientes de Asignar a LIID";
	public static final String HI1_MENU_NAME_REQUEST_REJECTED = "Rechazadas";
	public static final String HI1_MENU_NAME_HI1_ASIGNED = "Asignadas a LIID";
	
	public static final String HI1_EXTENSION_MENU_NAME_READY_TO_CHECK = "Pendientes de Confirmar";
	public static final String HI1_EXTENSION_MENU_NAME_REQUEST_SENT = "Enviadas";
	public static final String HI1_EXTENSION_MENU_NAME_REQUEST_ACCEPTED = "Confirmadas";
	public static final String HI1_EXTENSION_MENU_NAME_REQUEST_REJECTED = "Rechazadas";
	
	public static final String HI1_CESSATION_MENU_NAME_READY_TO_CHECK = "Pendientes de Confirmar";
	public static final String HI1_CESSATION_MENU_NAME_REQUEST_SENT = "Enviados";
	public static final String HI1_CESSATION_MENU_NAME_REQUEST_ACCEPTED = "Confirmados";
	public static final String HI1_CESSATION_MENU_NAME_REQUEST_REJECTED = "Rechazados";
	
	public static final String HI1_MENU_REQUEST_CREATED = "ALTAS CREADAS";
	public static final String HI1_MENU_EXTENSION_CREATED = "PRORROGAS CREADAS";
	public static final String HI1_MENU_CESSATION_CREATED = "CESES CREADOS";
	
	// Constantes para qtip HI1
	public static final String HI1_QTIP_DRAFT_SAVED = "Borrador Guardado";
	public static final String HI1_QTIP_REQUEST_SENT = "Pendiente de aprobar por el Administrador";
	public static final String HI1_QTIP_REQUEST_ACCEPTED = "Sin objetivo asignado";
	public static final String HI1_QTIP_REQUEST_REJECTED = "Rechazada por el Administrador";
	public static final String HI1_QTIP_HI1_ASIGNED = "Hi1 Asignada a LIID";
	
	public static final String HI1_EXTENSION_QTIP_REQUEST_SENT = "Pendiente de aprobar por el Administrador";
	public static final String HI1_EXTENSION_QTIP_REQUEST_ACCEPTED = "Sin objetivo asignado";
	public static final String HI1_EXTENSION_QTIP_REQUEST_REJECTED = "Rechazada por el Administrador";
	
	public static final String HI1_CESSATION_QTIP_REQUEST_SENT = "Pendiente de aprobar por el Administrador";
	public static final String HI1_CESSATION_QTIP_REQUEST_ACCEPTED = "Sin objetivo asignado";
	public static final String HI1_CESSATION_QTIP_REQUEST_REJECTED = "Rechazada por el Administrador";
	
	//Constantes para estados de HI1
	public static final int HI1_STATE_DRAFT_SAVED = 0;
	public static final int HI1_STATE_REQUEST_SENT = 1;
	public static final int HI1_STATE_REQUEST_ACCEPTED = 2;
	public static final int HI1_STATE_REQUEST_REJECTED = 3;
	public static final int HI1_STATE_REQUEST_ASIGNED = 4;
	
	//Constantes para Tipos de Solicitud de HI1
	public static final int HI1_NEW_REQUEST_TYPE = 1;
	public static final int HI1_EXTENSION_DATE_REQUEST_TYPE = 2;
	public static final int HI1_CESSATION_REQUEST_TYPE = 3;
	
	// Constantes para mensajes de prórrogas de HI1
	public static final String HI1_EXTENSION_REQUEST_SENT = "Pr&oacute;rroga HI1 <b>Enviada</b> correctamente.";
	public static final String HI1_EXTENSION_REQUEST_ACCEPTED = "Pr&oacute;rroga HI1 <b>Confirmada</b> correctamente.";
	public static final String HI1_EXTENSION_REQUEST_REJECTED = "Pr&oacute;rroga HI1 <b>Rechazada</b> correctamente.";
	
	// Constantes para mensajes de cesees de HI1
	public static final String HI1_CESSATION_REQUEST_SENT = "Cese HI1 <b>Enviado</b> correctamente.";
	public static final String HI1_CESSATION_REQUEST_ACCEPTED = "Cese HI1 <b>Confirmado</b> correctamente.";
	public static final String HI1_CESSATION_REQUEST_REJECTED = "Cese HI1 <b>Rechazado</b> correctamente.";
	
	//Constantes para prefijos de Prórrogas y Ceses
	public static final String HI1_EXTENSION_PREFIX = "PR";  //Tiene que estar formado por 'XX'
	public static final String HI1_CESSATION_PREFIX = "CS";  //Tiene que estar formado por 'XX'

	/**
	 * Método que devuelve si hay transcripción o no
	 * @param switchValue
	 * @return
	 */
	public static String hayDigest(int switchValue)
	{
		String itemDigest = "";
		switch(switchValue)
    	{
	    	case 0: itemDigest = "No";
	    	break;

	    	case 1: itemDigest = "Sí";
	    	break;
    	}

		return itemDigest;
	}

	/**
	 * Método que devuelve la importancia en forma de String
	 * @param switchValue
	 * @return
	 */
	public static String obtenerImportancia(int switchValue)
	{
		String importancia = "-";
		switch(switchValue)
    	{
	    	case 1: importancia = RELEVANCE_VALUE_1;
	    	break;

	    	case 4: importancia = RELEVANCE_VALUE_4;
	    	break;

	    	case 7: importancia = RELEVANCE_VALUE_7;
	    	break;
    	}

		return importancia;
	}

	/**
	 * Método que devuelve el estado de transcripción
	 * @param switchValue
	 * @return
	 */
	public static String obtenerPorHacer(int switchValue)
	{
		String transcription = "";
		switch(switchValue)
    	{
	    	case 0: transcription = "-";
	    	break;

	    	case 10: transcription = TRANSCRIPTION_VALUE_10;
	    	break;

	    	case 13: transcription = TRANSCRIPTION_VALUE_13;
	    	break;

	    	case 16: transcription = TRANSCRIPTION_VALUE_16;
	    	break;
    	}

		return transcription;
	}

	/**
	 * Método que devuelve true si el tipo de usuarioBean
	 * tiene menor jerarquía que un jefe de grupo
	 *
	 * @param tipoUsuario
	 * @return
	 */
	public static boolean jerarquiaMenorJefeGrupo(int tipoUsuario)
	{
		/*
		 * tipoUsuario == 1 => UsuarioBean Operador
		 * tipoUsuario == 5 => UsuarioBean Traductor
		*/
		return (tipoUsuario == 1 || tipoUsuario == 5);
	}
	
	/**
	 * Método que redirecciona el flujo al home de SILC
	 * @param req
	 * @param res
	 */
	public static void doRedirectToHome(HttpServletRequest req, HttpServletResponse res)
	{
		try 
		{
			//Generate a random number
			Random randomGenerator = new Random();
			int randomNumber = randomGenerator.nextInt(10000);
			
			//Redirect to SILC home. We add "randomParam" to avoid caching
			//System.out.println("\nRequest from => "+req.getServletPath()+"\nSESSION TIME OUT AND REDIRECT TO " +req.getScheme()+"://"+req.getServerName()+":"+req.getServerPort()+"/DpControlModule?randomParam="+randomNumber);
		
			res.sendRedirect(req.getScheme()+"://"+req.getServerName()+":"+req.getServerPort()+"/DpControlModule?randomParam="+randomNumber);
		} 
		catch (IOException e) 
		{
			logError.errorLog(UtilesServlet.class, e.getMessage(), e);
		}
	}
	
	/**
	 * Método que devuelve el icono del nodo del árbol de HI1,
	 * dependiendo del estado de la solicitud HI1
	 * 
	 * @param Hi1State
	 * @return
	 */
	public static String getHI1Icon(int tipoSolicitud, int Hi1State)
	{
		String hi1Icon = null;
		
		if(Hi1State >= 0)
		{
			hi1Icon = "hi1_type_"+tipoSolicitud+"_state_"+Hi1State;
		}
		else
		{
			hi1Icon = "hi1_type_"+tipoSolicitud+"_menu";
		}
				
		return hi1Icon;
	}
	
	/**
	 * Método que devuelve el qtip del nodo del árbol de HI1,
	 * dependiendo del estado de la solicitud HI1
	 * 
	 * @param tipoSolicitud
	 * @param Hi1State
	 * @return
	 */
	public static String getHI1Qtip(int tipoSolicitud, int Hi1State)
	{
		String hi1Qtip = null;
		
		switch(tipoSolicitud)
		{
			case HI1_NEW_REQUEST_TYPE:
				switch(Hi1State)
				{
					case 0:
						hi1Qtip = HI1_QTIP_DRAFT_SAVED;
						break;
					case 1:
						hi1Qtip = HI1_QTIP_REQUEST_SENT;
						break;
					case 2:
						hi1Qtip = HI1_QTIP_REQUEST_ACCEPTED;
						break;
					case 3:
						hi1Qtip = HI1_QTIP_REQUEST_REJECTED;
						break;
					case 4:
						hi1Qtip = HI1_QTIP_HI1_ASIGNED;
						break;
				}
				break;
			case HI1_EXTENSION_DATE_REQUEST_TYPE:
				switch(Hi1State)
				{
					case 1:
						hi1Qtip = HI1_EXTENSION_QTIP_REQUEST_SENT;
						break;
					case 2:
						hi1Qtip = HI1_EXTENSION_QTIP_REQUEST_ACCEPTED;
						break;
					case 3:
						hi1Qtip = HI1_EXTENSION_QTIP_REQUEST_REJECTED;
						break;
				}
				break;
			case HI1_CESSATION_REQUEST_TYPE:
				switch(Hi1State)
				{
					case 1:
						hi1Qtip = HI1_CESSATION_QTIP_REQUEST_SENT;
						break;
					case 2:
						hi1Qtip = HI1_CESSATION_QTIP_REQUEST_ACCEPTED;
						break;
					case 3:
						hi1Qtip = HI1_CESSATION_QTIP_REQUEST_REJECTED;
						break;
				}
				break;
		}
		return hi1Qtip;
	}
	
	/**
	 * Método que devuelve el nombre del nodo del árbol
	 * 
	 * @param tipoSolicitud
	 * @param refInterna
	 * @param counter
	 * @return
	 */
	public static String getHI1NodeText(int tipoSolicitud, String refInterna, int counter)
	{
		String hi1TextNode = null;
		
		switch(tipoSolicitud)
		{
		//Preparado para un posible cambio en la nomenclatura
			case HI1_NEW_REQUEST_TYPE:
				hi1TextNode = refInterna;
				break;
			case HI1_EXTENSION_DATE_REQUEST_TYPE:
				hi1TextNode = refInterna;
				break;
			case HI1_CESSATION_REQUEST_TYPE:
				hi1TextNode = refInterna;
				break;
		}
		return hi1TextNode;
	}
	
	/**
	 * Método que encripta una cadena de texto a formato SHA-1
	 * 
	 * @param password
	 * @return
	 */
	public static String encryptPasswordSHA1(String password)
	{
	    String sha1 = "";
	    if(password != null)
	    {
	    	try
		    {
		        MessageDigest crypt = MessageDigest.getInstance("SHA-1");
		        crypt.reset();
		        crypt.update(password.getBytes("UTF-8"));
		        sha1 = byteToHex(crypt.digest()).toUpperCase();
		    }
		    catch(NoSuchAlgorithmException e)
		    {
		    	logError.errorLog(UtilesServlet.class, e.getMessage(), e);
		    }
		    catch(UnsupportedEncodingException e)
		    {
		    	logError.errorLog(UtilesServlet.class, e.getMessage(), e);
		    }
	    }
	    
	    return sha1;
	}

	/**
	 * Método que convierte un vector de bytes a hexadecimal
	 * 
	 * @param hash
	 * @return
	 */
	public static String byteToHex(final byte[] hash)
	{
	    Formatter formatter = new Formatter();
	    for (byte b : hash)
	    {
	        formatter.format("%02x", b);
	    }
	    String result = formatter.toString();
	    formatter.close();
	    
	    return result;
	}
	//BorrComent hay que borrar este metodo ya que no se utiliza y es peligroso porque no se cierra el baos.
	/**
	 * Convierte el InputStream del file que viene en el request en un array de bytes
	 * @param stream
	 * @return
	 * @deprecated
	 */
	public static byte[] readFile(InputStream stream) 
	{
	    byte[] buffer = new byte[8192];
	    ByteArrayOutputStream baos = new ByteArrayOutputStream();

	    int bytesRead;
	    try {
			while ((bytesRead = stream.read(buffer)) != -1)
			{
			    baos.write(buffer, 0, bytesRead);
			}
		} catch (IOException e) {
			logError.errorLog(UtilesServlet.class, e.getMessage(), e);
		}
	    return baos.toByteArray();
	}
}
