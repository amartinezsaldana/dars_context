/**
 * Copyright 2013 Ministerio de Industria, EnergÃ­a y Turismo
 *
 * Este fichero es parte de "Componentes de Firma XAdES 1.1.7".
 *
 * Licencia con arreglo a la EUPL, VersiÃ³n 1.1 o â€“en cuanto sean aprobadas por la ComisiÃ³n Europeaâ€“ versiones posteriores de la EUPL (la Licencia);
 * Solo podrÃ¡ usarse esta obra si se respeta la Licencia.
 *
 * Puede obtenerse una copia de la Licencia en:
 *
 * http://joinup.ec.europa.eu/software/page/eupl/licence-eupl
 *
 * Salvo cuando lo exija la legislaciÃ³n aplicable o se acuerde por escrito, el programa distribuido con arreglo a la Licencia se distribuye Â«TAL CUALÂ»,
 * SIN GARANTÃ?AS NI CONDICIONES DE NINGÃšN TIPO, ni expresas ni implÃ­citas.
 * VÃ©ase la Licencia en el idioma concreto que rige los permisos y limitaciones que establece la Licencia.
 */
package signFormats;

import org.w3c.dom.Document;

import utilities.RdhiDigitalSignatureUtilities;
import utilities.Utiles;
import es.mityc.firmaJava.libreria.xades.DataToSign;
import es.mityc.firmaJava.libreria.xades.DataToSign.XADES_X_TYPES;
import es.mityc.firmaJava.libreria.xades.XAdESSchemas;
import es.mityc.firmaJava.role.SimpleClaimedRole;
import es.mityc.javasign.EnumFormatoFirma;
import es.mityc.javasign.certificate.ocsp.OCSPLiveConsultant;
import es.mityc.javasign.trust.TrustAbstract;
import es.mityc.javasign.trust.TrustFactory;
import es.mityc.javasign.ts.HTTPTimeStampGenerator;
import es.mityc.javasign.ts.TSPAlgoritmos;
import es.mityc.javasign.xml.refs.AllXMLToSign;
import es.mityc.javasign.xml.refs.ObjectToSign;
import exceptions.RdhiDigitalSignException;

/**
 * <p>
 * Clase de ejemplo para la firma XAdES-X-L (construida sobre una XAdES-X tipo
 * 1) enveloped de un documento
 * </p>
 * <p>
 * Para realizar la firma se utilizarÃ¡ el almacÃ©n PKCS#12 definido en la
 * constante <code>GenericXMLSignature.PKCS12_FILE</code>, al que se accederÃ¡
 * mediante la password definida en la constante
 * <code>GenericXMLSignature.PKCS12_PASSWORD</code>. El directorio donde quedarÃ¡
 * el archivo XML resultante serÃ¡ el indicado en al constante
 * <code>GenericXMLSignature.OUTPUT_DIRECTORY</code>
 * </p>
 * 
 */
public class RdhiXAdESXLSignature extends RdhiGenericXMLSignature {

    /**
     * <p>
     * Nombre del validador de confianza a utilizar
     * </p>
     */
    private final static String TRUSTER_NAME = "my";

//    /**
//     * <p>
//     * URL de una TSA para poder hacer el sellado de tiempo
//     * </p>
//     */
//    private final static String URL_TSA = "";

    /**
     * <p>
     * URL de un OCSP para hacer las validaciones de los certificados
     * </p>
     */
    private final static String URL_OCSP = "";

    
	/**
	 * Constructor
	 */
	public RdhiXAdESXLSignature() {
	}

//	/**
//     * <p>
//     * Punto de entrada al programa
//     * </p>
//     * 
//     * @param args
//     *            Argumentos del programa
//     * @throws RdhiDigitalSignException 
//     */
//    public static void main(String[] args){
//        RdhiXAdESXLSignature signature = new RdhiXAdESXLSignature();
//        //String pathReourceToSign = "C:/CNI01_FTE_R2B05_000420_15_20150212173716_rqmsg.xml";
//        String pathReourceToSign = "C:/CNI01_FTE_R1A01_000001_15_20150226113505_rqmsg.xml";
//        try {
//			signature.generateDigitalSignature(pathReourceToSign);
//		} catch (RdhiDigitalSignException e) {
//			e.printStackTrace();
//		}
//    }

    @Override
    /**
     * Método que obtiene los datos a firmar
     */
    public DataToSign createDataToSign(byte[] fileBytes) throws RdhiDigitalSignException{
    	
    	/**
    	 * DOCU en http://oficinavirtual.mityc.es/componentes/mityclibxades/integrator-guide/xades-xl-sign.html
    	 */
    	DataToSign dataToSign = new DataToSign();
    	
    	try
    	{
            // Configuramos el formato de firma y el tipo
//TODO cambiar a XAdES_XL
            dataToSign.setXadesFormat(EnumFormatoFirma.XAdES_BES);
            dataToSign.setXAdESXType(XADES_X_TYPES.TYPE_1);
            
            /*************************************************************************************************************************************
             * Validador de confianza de certificados
             * 
             * NOSOTROS NO LO VAMOS A UTILIZAR, YA QUE CONFIAMOS EN LA VALIDEZ 
             * DEL ESTADO DE NUESTRO CERTIFICADO
             */
//            TrustAbstract truster = TrustFactory.getInstance().getTruster(TRUSTER_NAME);
//            if (truster == null) {
//            	RdhiDigitalSignException rdhiDSEx = new RdhiDigitalSignException("No se ha encontrado el validador de confianza");
//            	Utiles.logError.errorLog(this.getClass(), "No se ha encontrado el validador de confianza", rdhiDSEx);
//    			throw rdhiDSEx;
//            }
//            // Se establece el validador OCSP a utilizar 
//            dataToSign.setCertStatusManager(new OCSPLiveConsultant(URL_OCSP, truster));
            /***************************************************************************************************************************************/
            /***************************************************************************************************************************************/
            
            // Se establece el generador de sellos de tiempo a utilizar
//TODO DARS: Comentamos las 2 siguientes líneas ya que al no crear una XAdES_XL, al parar el tomcat, 
            //éste se queda con un hilo abierto que nunca se consume
//            String urlTSA = RdhiDigitalSignatureUtilities.getPropertyValue("tsa_server_url", "Configuration.properties");
//            dataToSign.setTimeStampGenerator(new HTTPTimeStampGenerator(urlTSA, TSPAlgoritmos.SHA1));
            
            // Establecemos el esquema (1.3.2 es actualmente la última versión de XAdES)
            dataToSign.setEsquema(XAdESSchemas.XAdES_132);
            
            // Establecemos la codificación del XML a firmar. El estándar recomienda que sea UTF-8.
            dataToSign.setXMLEncoding("UTF-8");
            
            // Se añade un rol de firma. Establecems el rol que juega el ente firmante
            String rol = RdhiDigitalSignatureUtilities.getPropertyValue("signer_role", "Configuration.properties");
            if(rol == null || "".equals(rol))
            	throw(new RdhiDigitalSignException());
            dataToSign.addClaimedRol(new SimpleClaimedRole(rol));
            
            // Indicamos que queremos que la firma sea un nodo de un XML determinado, es decir, queremos crear un contenedor de firma
            dataToSign.setEnveloped(true);
            Document docToSign = getDocumentFromFilePath(fileBytes);
            dataToSign.setDocument(docToSign);
            
            /*
             * Colocamos el nodo de firma en un nodo determinado. Para ello hacemos uso del método setParentSignNode(String parentNode), 
             * que recibe como argumento el Id del nodo en el que se desea insertar la firma.
             */
            dataToSign.setParentSignNode("retainedDataMessage");
            
            /*
             * Indicamos qué es lo que queremos firmar
             * 
             * Mediante el método addObject se podrían añadir tantos objetos a firmar como se deseen. 
             * El constructor ObjectToSign recibe los siguientes parámetros:
             * 		- El objeto a firmar. Puesto que se quiere firmar todo el documento XML, se usa el objeto AllXMLToSign.
				  	- Descripción del objeto a firmar. Se trata de un valor opcional para aportar información extra.
					- Objecto identificador del objeto descrito. Actualmente no se está usando. Se permite para total compatibilidad con el formato XAdES.
					- Tipo MIME del objeto descrito: En este caso, puesto que estamos firmando un documento XML se usa "text/xml".
					- Codificación del objeto firmado. En el caso de que se estuviera firmando un documento binario que está codificado en Base64 se podría usar la constante URI_BASE_64 
					  de la clase ConstantesXADES. 
					  Nosotros, puesto que se estamos firmando el propio XML, este parámetro lo pasamos con valor null
             */
            dataToSign.addObject(new ObjectToSign(new AllXMLToSign(), "Ejemplo de firma", null, "text/xml", null));
    	}
    	catch(RdhiDigitalSignException e)
    	{
    		Utiles.logError.errorLog(this.getClass(), "Error al obtener los datos a firmar.", e);
	    	throw new RdhiDigitalSignException(e.getMessage());
    	}
    	catch(Exception e)
    	{
    		Utiles.logError.errorLog(this.getClass(), "Error al obtener los datos a firmar.", e);
	    	throw new RdhiDigitalSignException(e.getMessage());
    	}
        
        return dataToSign;
    }

    @Override
	protected DataToSign createDataToSign() throws RdhiDigitalSignException {
		return null;
	}

}
