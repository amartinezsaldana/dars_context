package utilities;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;

import javax.xml.XMLConstants;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;

import mappers.RdhiPrefixMapper;

import org.xml.sax.SAXException;

import utilities.constants.Constants;
import utilities.constants.SemaphoreConstants;
import utilities.semaphores.SemaphoreAdmin;
import exceptions.RdhiException;
import exceptions.RdhiNoPropertyFoundException;
import generatedClasses.ObjectFactory;

public abstract class RdhiJAXBContextSingleton extends JAXBContext {

	private static JAXBContext jaxbMarshallerContextInstance = null;
	private static JAXBContext jaxbUnmarshallerContextInstance = null;
	public static Validator jaxbValidator = null;
	
	protected RdhiJAXBContextSingleton() {
		// Solo para la instanciación por defecto
	}
	
	/**
	 * Método que genera una instancia "única" de la clase Validator, que se utilizará 
	 * para validar un fichero XML contar el XSD indicado
	 * 
	 * La segunda y más veces que se ejecute este método, éste devolverá la instancia ya creada anteriormente,
	 * no una nueva.
	 * 
	 * 
	 * @return
	 * @throws SAXException
	 * @throws RdhiException 
	 */
	public static Validator getSingletonValidatorInstance() throws SAXException, RdhiException{
		SemaphoreAdmin sa= null;
		if(jaxbValidator == null) {
			sa = SemaphoreAdmin.getInstance();
			sa.useSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_VALIDATOR);
			if(jaxbValidator == null) {
				try {
					Utiles.log.infoLog("-- VALIDACIÓN. Iniciando validador");
	
					String resourcesPath = Utiles.getResourcesPath(); //El esquema xsd se encuentra dentro del modulo Web
					
					Utiles.log.infoLog("Creamos la instancia SchemaFactory");
					SchemaFactory schemaFactory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
					Utiles.log.infoLog("OK - Instancia creada");
					
					Utiles.log.infoLog("Obtenemos el path del xsd");
					String xsdFilePath = resourcesPath.concat(Constants.RDHI_JAXB_FILE_PATH);
					Utiles.log.infoLog("OK - Path del xsd: "+xsdFilePath);
					
					Utiles.log.infoLog("Creamos objeto File");
					File xsdFile = new File(xsdFilePath);
					
					Utiles.log.infoLog("Se configura el schema al SchemaFactory con: "+xsdFile.getAbsolutePath());
					Schema schema = schemaFactory.newSchema(xsdFile);
					Utiles.log.infoLog("OK - schema configurado en SchemaFactory");
					
					jaxbValidator = schema.newValidator();
				}catch(SAXException e) {
					sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_VALIDATOR);
					Utiles.logError.errorLog(RdhiJAXBContextSingleton.class, e.getMessage(), e);
					throw e;

				} catch (RdhiException e) {
					sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_VALIDATOR);
					Utiles.logError.errorLog(RdhiJAXBContextSingleton.class, e.getMessage(), e);
					throw e;
				}
			}
			sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_VALIDATOR);
		}
		return jaxbValidator;
	}
	   
	/**
	 * Método que genera una instancia "única" de la clase JAXBContext, y que configura
	 * las propiedades de su Marshaller solamente una vez también.
	 * 
	 * La segunda y más veces que se ejecute este método, éste devolverá la instancia ya creada anteriormente,
	 * no una nueva.
	 * 
	 * 
	 * @return
	 * @throws Exception 
	 * @throws RdhiNoPropertyFoundException 
	 * @throws URISyntaxException 
	 * @throws IOException 
	 * @throws FileNotFoundException 
	 */
	public static JAXBContext getSingletonMarshallerInstance() throws FileNotFoundException, IOException, URISyntaxException, Exception  {
	    
		if(jaxbMarshallerContextInstance == null) {
			SemaphoreAdmin sa = SemaphoreAdmin.getInstance();
			sa.useSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_MARSHAL);
			if(jaxbMarshallerContextInstance == null) {
				Utiles.log.infoLog("utilities.RdhiJAXBContextSingleton -- Creamos la instancia al ObjectFactory del Marshaller");
				jaxbMarshallerContextInstance = JAXBContext.newInstance(ObjectFactory.class);
			}
			sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_MARSHAL);
		}
		return jaxbMarshallerContextInstance;
	}
	
	/**
	 * Método que genera una instancia "única" de la clase JAXBContext, y que configura
	 * las propiedades de su Unmarshaller solamente una vez también.
	 * 
	 * La segunda y más veces que se ejecute este método, éste devolverá la instancia ya creada anteriormente,
	 * no una nueva.
	 * 
	 * @return
	 * @throws JAXBException
	 * @throws RdhiException
	 * @throws SAXException
	 */
	public static JAXBContext getSingletonUnmarshallerInstance() throws JAXBException, SAXException, FileNotFoundException, IOException, Exception {
	    
		//String resourcesPath = Utiles.getResourcesPath(); //El esquema xsd se encuentra dentro del modulo Web
		
		if(jaxbUnmarshallerContextInstance == null) {
			SemaphoreAdmin sa = SemaphoreAdmin.getInstance();
			sa.useSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_UNMARSHAL);
			if(jaxbUnmarshallerContextInstance == null) {
				Utiles.log.infoLog("Creamos la instancia al ObjectFactory del Unmarshaller");
				jaxbUnmarshallerContextInstance = JAXBContext.newInstance(ObjectFactory.class);
			}
			sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_UNMARSHAL);
		}
		return jaxbUnmarshallerContextInstance;
	}
}
