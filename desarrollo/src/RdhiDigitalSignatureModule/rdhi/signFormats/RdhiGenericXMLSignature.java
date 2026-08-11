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

import issues.PassStoreKS;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.xml.sax.SAXException;

import utilities.RdhiDigitalSignatureUtilities;
import utilities.Utiles;
import utilities.constants.Constants;
import es.mityc.firmaJava.libreria.xades.DataToSign;
import es.mityc.firmaJava.libreria.xades.FirmaXML;
import es.mityc.firmaJava.libreria.xades.errores.FirmaXMLError;
import es.mityc.javasign.pkstore.CertStoreException;
import es.mityc.javasign.pkstore.IPKStoreManager;
import es.mityc.javasign.pkstore.keystore.KSStore;
import exceptions.RdhiDigitalSignException;
import exceptions.RdhiException;

/**
 * <p>
 * Clase base que deberÃ­an extender los diferentes ejemplos para realizar firmas
 * XML.
 * </p>
 * 
 */
public abstract class RdhiGenericXMLSignature {

    /**
     * <p>
     * Directorio donde se almacenará el resultado de la firma
     * </p>
     */
    public final static String OUTPUT_DIRECTORY = ".";

    /**
     * Metodo que genera la firma de los datos
     * creados por el método abstracto "createDataToSign" mediante el
     * certificado declarado en la constante "PKCS12_FILE". El
     * resultado del proceso de firma será incluido en el propio XML firmado, 
     * en el nodo "<ds:Signature>"
     * 
     * @param pathReourceToSign
     * @return 
     * @throws RdhiDigitalSignException
     */
    public byte[] generateDigitalSignature(byte[] fileBytes) throws RdhiDigitalSignException{

    	try
    	{
    		/*
             * 1 - OBTENER DEL GESTOR DE CLAVES
             * Obtenemos un gestor de claves (instancia de la clase IPKStoreManager de la librería MITyCLibAPI). 
             * Utilizamos un almacén PKCS#12 aunque se podría haber usado otro tipo de almacén.
             */
    		Utiles.log.infoLog("Obteniendo el gestor de claves...");
            IPKStoreManager storeManager = getPKStoreManager();
            Utiles.log.infoLog("OK-Gestor de claves obtenido correctamente.");

            /*
             * 2 - OBTENER EL CERTIFICADO
             * Obtener el certificado con el que se desea firmar, utilizando para ello el gestor de claves obtenido anteriormente.
             * Utilizaremos el primer certificado del almacen.
             */
            Utiles.log.infoLog("Obteniendo el certificado...");
            X509Certificate certificate = getFirstCertificate(storeManager);
            Utiles.log.infoLog("OK-Certificado obtenido correctamente.");
            
            /*
             * 3 - 	OBTENER LA CLAVE PRIVADA DEL CERTIFICADO
             * Obtención de la clave privada asociada al certificado anterior.
             */
            Utiles.log.infoLog("Obteniendo la clave privada del certificado...");
            PrivateKey privateKey = storeManager.getPrivateKey(certificate);
            Utiles.log.infoLog("OK-Clave privada del certificado obtenida correctamente.");

            /*
             * 4 - OBTENER EL PROVIDER
             * Obtención del provider encargado de realizar las funciones criptográficas
             */
            Utiles.log.infoLog("Obteniendo provider...");
            Provider provider = storeManager.getProvider(certificate);
            Utiles.log.infoLog("OK-Provider obtenido correctamente.");

            /*
             * 5 - OBTENER LOS DATOS A FIRMAR Y EL TIPO DE FIRMA
             * Creación del objeto que contiene tanto los datos a firmar como la
             * configuración del tipo de firma (En nuestro caso, XAdES-XL Enveloped)
             */
            Utiles.log.infoLog("Obteniendo los datos a firmar...");
            DataToSign dataToSign = createDataToSign(fileBytes);
            Utiles.log.infoLog("OK-Datos a firmar obtenidos correctamente.");

            /*
             * 6 - OBTENER EL OBJETO ENCARCADO DE FIRMAR
             * Creación del objeto encargado de realizar la firma
             */
            Utiles.log.infoLog("Obteniendo el objeto de firma...");
            FirmaXML firma = new FirmaXML();
            Utiles.log.infoLog("OK-Objeto de firma obtenido correctamente.");

            /*
             * 7 - EJECUTAR FIRMA
             * Firmamos el documento
             * 
             * El resultado de la operación de firma es un documento XML 
             * representado mediante un objeto de la clase org.w3c.dom.Document del API de Java
             */
            Utiles.log.infoLog("Ejecutando firma...");
            Object[] res = firma.signFile(certificate, dataToSign, privateKey, provider);
            Document docSigned = (Document) res[0];
            Utiles.log.infoLog("OK-Firma ejecutada correctamente.");
            
            /*
             * 8 - Guardamos el XML con la firma
             * Guardamos la firma
             */
            
            //saveDocumentToFile(docSigned, getSignatureFileName());
            Utiles.log.infoLog("Guardando firma...");
            byte[] ficheroFirmado = saveDocumentToFile(docSigned);
            return ficheroFirmado;
    	}
    	catch (TransformerException e) {
        	Utiles.logError.errorLog(this.getClass(), "Error al guardar el documento firmado", e);
        	throw new RdhiDigitalSignException(e.getMessage());
		}
    	catch (FileNotFoundException e) {
    		//Excepción lanzada en punto 8
    		Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
	    	throw new RdhiDigitalSignException(e.getMessage());
		}
    	catch (CertStoreException e) {
    		//Excepción lanzada en punto 3 - Obtención de la clave privada del certificado
    		Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
	    	throw new RdhiDigitalSignException(e.getMessage());
		}
    	catch (KeyStoreException e) {
    		//Excepción lanzada en punto 1 - OBTENER DEL GESTOR DE CLAVES
        	Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
        	throw new RdhiDigitalSignException(e.getMessage());
        } 
    	catch (NoSuchAlgorithmException e) {
    		//Excepción lanzada en punto 1 - OBTENER DEL GESTOR DE CLAVES
        	Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
        	throw new RdhiDigitalSignException(e.getMessage());
        } 
    	catch (CertificateException e) {
    		//Excepción lanzada en punto 1 - OBTENER DEL GESTOR DE CLAVES
        	Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
        	throw new RdhiDigitalSignException(e.getMessage());
        } 
    	catch (IOException e) {
    		//Excepción lanzada en punto 1 - OBTENER DEL GESTOR DE CLAVES
        	Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
        	throw new RdhiDigitalSignException(e.getMessage());
        }
    	catch (RdhiException e) {
    		//Excepción lanzada en punto 1 - OBTENER DEL GESTOR DE CLAVES
        	Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
        	throw new RdhiDigitalSignException(e.getMessage());
        }
    	catch(FirmaXMLError e)
    	{
    		//Excepción lanzada en punto 7 - EJECUTAR FIRMA
        	Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
        	throw new RdhiDigitalSignException(e.getMessage());
    	}
    	catch(Exception ex)
    	{
    		Utiles.logError.errorLog(this.getClass(), "Error en el proceso de firma.", ex);
	    	throw new RdhiDigitalSignException(ex.getMessage());
    	} 
        
    }
    
    public static String docToString(Document doc) {
        try {
            StringWriter sw = new StringWriter();
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "no");
            transformer.setOutputProperty(OutputKeys.METHOD, Constants.XML_EXTENSION);
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");

            transformer.transform(new DOMSource(doc), new StreamResult(sw));
            return sw.toString();
        } catch (Exception ex) {
            throw new RuntimeException("Error converting to String", ex);
        }
    }

    /**
     * <p>
     * Crea el objeto DataToSign que contiene toda la informaciÃ³n de la firma
     * que se desea realizar. Todas las implementaciones deberÃ¡n proporcionar
     * una implementaciÃ³n de este mÃ©todo
     * </p>
     * 
     * @return El objeto DataToSign que contiene toda la informaciÃ³n de la firma
     *         a realizar
     */
    protected abstract DataToSign createDataToSign() throws RdhiDigitalSignException;
    
    /**
     * <p>
     * Crea el objeto DataToSign que contiene toda la informacion de la firma
     * que se desea realizar. Todas las implementaciones deberan proporcionar
     * una implementacion de este metodo
     * </p>
     * 
     * @param pathReourceToSign - Ruta del xml que se quiere firmar
     * @return El objeto DataToSign que contiene toda la informacion de la firma
     *         a realizar
     * @throws RdhiDigitalSignException
     */
    protected abstract DataToSign createDataToSign(byte[] pathReourceToSign) throws RdhiDigitalSignException;

     /**
     * <p>
     * Escribe el documento a un fichero.
     * </p>
     * 
     * @param document
     *            El documento a imprmir
     * @param pathfile
     *            El path del fichero donde se quiere escribir.
     * @throws RdhiDigitalSignException 
     * @throws TransformerException 
     * @throws IOException 
     */
    private byte[] saveDocumentToFile(Document document) throws TransformerException {
        try {
        	return RdhiDigitalSignatureUtilities.saveDocumentToFile(document);
        }
        catch (TransformerException e) {
        	Utiles.logError.errorLog(this.getClass(), "Error al guardar el documento firmado", e);
        	throw e;
		}
        catch (IOException e) {
        	Utiles.logError.errorLog(this.getClass(), "Error al guardar el documento firmado", e);
        	throw new TransformerException(e.getMessage());
		}
    }

    /**
     * <p>
     * Escribe el documento a un fichero. Esta implementacion es insegura ya que
     * dependiendo del gestor de transformadas el contenido podrÃ­a ser alterado,
     * con lo que el XML escrito no serÃ­a correcto desde el punto de vista de
     * validez de la firma.
     * </p>
     * 
     * @param document
     *            El documento a imprmir
     * @param pathfile
     *            El path del fichero donde se quiere escribir.
     */
    @SuppressWarnings("unused")
    private void saveDocumentToFileUnsafeMode(Document document, String pathfile) {
        TransformerFactory tfactory = TransformerFactory.newInstance();
        Transformer serializer;
        try {
            serializer = tfactory.newTransformer();

            serializer.transform(new DOMSource(document), new StreamResult(new File(pathfile)));
        } catch (TransformerException e) {
            System.err.println("Error al salvar el documento");
            e.printStackTrace();
            System.exit(-1);
        }
    }

    /**
     * <p>
     * Devuelve el <code>Document</code> correspondiente al
     * <code>resource</code> pasado como parÃ¡metro
     * </p>
     * 
     * @param resource
     *            El recurso que se desea obtener
     * @return El <code>Document</code> asociado al <code>resource</code>
     */
    protected Document getDocument(String resource) {
        Document doc = null;
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.setNamespaceAware(true);
        try {
            doc = dbf.newDocumentBuilder().parse(this.getClass().getResourceAsStream(resource));
        } catch (ParserConfigurationException ex) {
            System.err.println("Error al parsear el documento");
            ex.printStackTrace();
            System.exit(-1);
        } catch (SAXException ex) {
            System.err.println("Error al parsear el documento");
            ex.printStackTrace();
            System.exit(-1);
        } catch (IOException ex) {
            System.err.println("Error al parsear el documento");
            ex.printStackTrace();
            System.exit(-1);
        } catch (IllegalArgumentException ex) {
            System.err.println("Error al parsear el documento");
            ex.printStackTrace();
            System.exit(-1);
        }
        return doc;
    }
    
    /**
     * Devuelve el "Document" correspondiente al
     * path pasado como parámetro
     * 
     * @param filePath
     *            El fichero que se desea obtener
     * @return El Document asociado al filePath
     * @throws RdhiDigitalSignException 
     * @throws IOException 
     */
    protected Document getDocumentFromFilePath(byte[] fileBytes) throws RdhiDigitalSignException, IOException {
        Document doc = null;
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.setNamespaceAware(true);
        //Usamos FileInputStream para los paths con caracteres con eNe
        ByteArrayInputStream bais = null;
        try {
        	//Usamos FileInputStream para crear el document con el path recibido
        	bais = new ByteArrayInputStream(fileBytes);
            doc = dbf.newDocumentBuilder().parse(bais);
        } catch (ParserConfigurationException ex) {
        	Utiles.logError.errorLog(this.getClass(), "Error al parsear el documento. Error al obtener el tipo 'Document' ", ex);
        	throw new RdhiDigitalSignException(ex.getMessage());
        } catch (SAXException ex) {
        	Utiles.logError.errorLog(this.getClass(), "Error al parsear el documento. Error al obtener el tipo 'Document' ", ex);
        	throw new RdhiDigitalSignException(ex.getMessage());
        } catch (FileNotFoundException ex) {
        	Utiles.logError.errorLog(this.getClass(), "Error al parsear el documento. Error al obtener el tipo 'Document' ", ex);
        	throw new RdhiDigitalSignException(ex.getMessage());
        } catch (IOException ex) {
        	Utiles.logError.errorLog(this.getClass(), "Error al parsear el documento. Error al obtener el tipo 'Document' ", ex);
        	throw new RdhiDigitalSignException(ex.getMessage());
        } catch (IllegalArgumentException ex) {
        	Utiles.logError.errorLog(this.getClass(), "Error al parsear el documento. Error al obtener el tipo 'Document' ", ex);
        	throw new RdhiDigitalSignException(ex.getMessage());
        } catch (Exception ex) {
        	Utiles.logError.errorLog(this.getClass(), "Error al parsear el documento. Error al obtener el tipo 'Document' ", ex);
        	throw new RdhiDigitalSignException(ex.getMessage());
        } finally {
        	//cerramos para no bloquear el fichero
        	//SIEMPRE tenemos que CERRAR EL FILEINPUTSTREAM para no dejar BLOQUEADO EL FICHERO
        	if (bais != null)
        		bais.close();
        }
        return doc;
    }

    /**
     * <p>
     * Devuelve el contenido del documento XML
     * correspondiente al <code>resource</code> pasado como parÃ¡metro
     * </p> como un <code>String</code>
     * 
     * @param resource
     *            El recurso que se desea obtener
     * @return El contenido del documento XML como un <code>String</code>
     */
    protected String getDocumentAsString(String resource) {
        Document doc = getDocument(resource);
        TransformerFactory tfactory = TransformerFactory.newInstance();
        Transformer serializer;
        StringWriter stringWriter = new StringWriter();
        try {
            serializer = tfactory.newTransformer();
            serializer.transform(new DOMSource(doc), new StreamResult(stringWriter));
        } catch (TransformerException e) {
            System.err.println("Error al imprimir el documento");
            e.printStackTrace();
            System.exit(-1);
        }

        return stringWriter.toString();
    }

    /**
     * Devuelve el gestor de claves que se va a utilizar
     * 
     * @return El gestor de claves que se va a utilizar</p>
     * @throws RdhiDigitalSignException 
     * @throws KeyStoreException 
     * @throws NoSuchAlgorithmException 
     * @throws CertificateException 
     * @throws IOException 
     * @throws RdhiException 
     */
    private IPKStoreManager getPKStoreManager() throws KeyStoreException, NoSuchAlgorithmException, CertificateException, IOException, RdhiException {
        IPKStoreManager storeManager = null;
        try {
            KeyStore ks = KeyStore.getInstance("PKCS12");
            
            //Obtenemos las propiedades que indican la ruta y el password del certificado
            String resource = Utiles.readConfigWithException("PKCS12_RESOURCE","SignatureWebServiceDars");
            String pass = Utiles.readConfigWithException("PKCS12_PASSWORD");
            
            //Generamos el inputStream con el certificado
            InputStream certInputStream = new FileInputStream(new File(resource));
            
            ks.load(certInputStream, pass.toCharArray());
            storeManager = new KSStore(ks, new PassStoreKS(pass));
        } catch (KeyStoreException ex) {
        	Utiles.logError.errorLog(this.getClass(), "El gestor de claves no se ha obtenido correctamente. No se puede generar KeyStore PKCS12", ex);
        	throw ex;
        } catch (NoSuchAlgorithmException ex) {
        	Utiles.logError.errorLog(this.getClass(), "El gestor de claves no se ha obtenido correctamente. No se puede generar KeyStore PKCS12", ex);
        	throw ex;
        } catch (CertificateException ex) {
        	Utiles.logError.errorLog(this.getClass(), "El gestor de claves no se ha obtenido correctamente. No se puede generar KeyStore PKCS12", ex);
        	throw ex;
        } catch (IOException ex) {
        	Utiles.logError.errorLog(this.getClass(), "El gestor de claves no se ha obtenido correctamente. No se puede generar KeyStore PKCS12", ex);
        	throw ex;
        }catch (Exception ex) {
        	Utiles.logError.errorLog(this.getClass(), "El gestor de claves no se ha obtenido correctamente. No se puede generar KeyStore PKCS12", ex);
        	throw new RdhiException(ex.getMessage());
        }
        return storeManager;
    }

    /**
     * Recupera el primero de los certificados del almacén.
     * 
     * @param storeManager
     *            Interfaz de acceso al almacén
     * @return Primer certificado disponible en el almacén
     * @throws RdhiDigitalSignException 
     */
    private X509Certificate getFirstCertificate(final IPKStoreManager storeManager) throws RdhiDigitalSignException {
        List<X509Certificate> certs = null;
        try {
            certs = storeManager.getSignCertificates();
        } catch (CertStoreException ex) {
        	Utiles.logError.errorLog(this.getClass(), "Fallo obteniendo listado de certificados. Lista de certificados vacía", ex);
	    	throw new RdhiDigitalSignException(ex.getMessage());
	    } catch (Exception ex) {
	    	Utiles.logError.errorLog(this.getClass(), "Fallo obteniendo listado de certificados. Lista de certificados vacía", ex);
	    	throw new RdhiDigitalSignException(ex.getMessage());
	    }

        X509Certificate certificate = certs.get(0);
        return certificate;
    }
}
