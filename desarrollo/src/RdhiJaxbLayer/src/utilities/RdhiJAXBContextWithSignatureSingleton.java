package utilities;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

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
import generatedClasses.ObjectFactory;

public abstract class RdhiJAXBContextWithSignatureSingleton extends JAXBContext {

	private static JAXBContext jaxbMarshallerContextInstance = null;
	private static JAXBContext jaxbUnmarshallerContextInstance = null;
	public static Marshaller jaxbMarshaller = null;
	public static Unmarshaller jaxbUnmarshaller = null;
	public static Validator jaxbValidator = null;
	
	protected RdhiJAXBContextWithSignatureSingleton() {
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
		
		if(jaxbValidator == null) {
			SemaphoreAdmin sa = SemaphoreAdmin.getInstance();
			sa.useSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_SING_VALIDATOR);
			if(jaxbValidator == null) {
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
			}
			sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_SING_VALIDATOR);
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
	 * @throws JAXBException
	 * @throws RdhiException
	 * @throws SAXException
	 */
	public static JAXBContext getSingletonMarshallerInstance() throws JAXBException, SAXException, RdhiException  {
	    
		if(jaxbMarshallerContextInstance == null) {
			SemaphoreAdmin sa = SemaphoreAdmin.getInstance();
			sa.useSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_SING_MARSHAL);
			if(jaxbMarshallerContextInstance == null) {
				Utiles.log.infoLog("utilities.RdhiJAXBContextSingleton -- Creamos la instancia al ObjectFactory del Marshaller");
				jaxbMarshallerContextInstance = JAXBContext.newInstance(ObjectFactory.class);

				jaxbMarshaller = jaxbMarshallerContextInstance.createMarshaller();

				/**
				 * YA NO CONFIGURAMOS EL ESQUEMA EN EL MARSHALLER, YA QUE NO QUEREMOS QUE VALIDE PARA QUE GENERE EL XML
				 * SIN EL BLOQUE DE FIRMA.
				 * 
				 * AHORA TRAS HACER EL MARSHAL, INSERTAMOS LA FIRMA EN EL XML Y POSTERIORMENTE VALIDAMOS EL FICHERO CONTRA EL XSD.
				 */
				// setting a schema on the marshaller instance to activate validation against given XML schema
				//			Utiles.log.infoLog("utilities.RdhiJAXBContextSingleton -- Creamos la instancia al archivo XSD para su validacion");
				// 	        jaxbMarshaller.setSchema(SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI).newSchema(new File(webContentPath.concat(jaxbSchemaLocation))));

				// output pretty printed
				jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
				// writing header of a file
				//jaxbMarshaller.setProperty(Marshaller.JAXB_NO_NAMESPACE_SCHEMA_LOCATION, "..\\RDHI\\JAXB\\xsdSources\\RetainedDataHeader.xsd");
				jaxbMarshaller.setProperty(Marshaller.JAXB_SCHEMA_LOCATION, "http://www.w3.org/2001/XMLSchema http://www.w3.org/2001/XMLSchema-instance");

				jaxbMarshaller.setProperty("com.sun.xml.internal.bind.namespacePrefixMapper", new RdhiPrefixMapper());
			}
			sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_SING_MARSHAL);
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
			sa.useSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_SING_UNMARSHAL);
			if(jaxbUnmarshallerContextInstance == null) {
				Utiles.log.infoLog("Creamos la instancia al ObjectFactory del Unmarshaller");
				jaxbUnmarshallerContextInstance = JAXBContext.newInstance(ObjectFactory.class);
				
				jaxbUnmarshaller = jaxbUnmarshallerContextInstance.createUnmarshaller();
			}
			sa.releaseSmfr(SemaphoreConstants.SMFRKEY_JAXB_RDHI_SING_UNMARSHAL);
		}
		return jaxbUnmarshallerContextInstance;
	}
}
