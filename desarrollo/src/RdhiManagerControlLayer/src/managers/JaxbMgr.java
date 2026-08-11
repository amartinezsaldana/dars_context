/**
 * 
 * Manager encargado de las operaciones llevadas a cabo 
 * con clases JAXB
 * 
 */
package managers;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.MarshalException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.PropertyException;
import javax.xml.bind.UnmarshalException;
import javax.xml.bind.Unmarshaller;

import mappers.RdhiPrefixMapper;

import org.xml.sax.SAXException;

import utilities.RdhiJAXBContextSingleton;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.ErrorMessageConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import exceptions.RdhiXmlTechnicalErrorException;
import generatedClasses.ObjectFactory;
import generatedClasses.RetainedDataMessage;

public class JaxbMgr extends AbstractMgr {
	
	/**
	 * Metodo encargado de generar el archivo XML
	 * @param retainedDataMessage
	 * @return
	 * @throws RdhiManagerException
	 */
	public void doMarshal(RetainedDataMessage retainedDataMessage, String filePath, String fileName) throws RdhiManagerException{
		

		try
		{
			ObjectFactory factory = new ObjectFactory();
			File xmlGeneratedPathFile = new File(filePath);
			File xmlGeneratedFile = new File(filePath.concat(fileName));
			if (!xmlGeneratedPathFile.isDirectory()){
				infoLog("-- El directorio no existe asi que vamos a crearlo");
				xmlGeneratedPathFile.mkdirs();
				if (xmlGeneratedPathFile.isDirectory()){
					infoLog("-- Carpeta creada correctamente");
				}
				else
				{
					infoErrorLog("-- Error al crear la carpeta");
					throw new RdhiManagerException("-- Error al crear la carpeta");
				}
			}
			
			/* Creamos una instancia de nuestro Singleton de tipo JAXBContext y 
			 * configuramos todas sus propiedades */
			/**/
			/* Singleton => la instancia a la clase se crea solo una vez, 
			 *              las demás veces se reutiliza la instancia que ya existe */	 
			JAXBContext jaxbContext = RdhiJAXBContextSingleton.getSingletonMarshallerInstance();
	        /* Accedemos al atributo "Marshaller" de nuestra clase (única) */
	        Marshaller jaxbMarshaller = getMarshallerInstance(jaxbContext);
	        
	        // Defining root element 
	        infoLog("-- Determinamos el elemento raiz del archivo");
	        JAXBElement<RetainedDataMessage> element = factory.createRetainedDataMessage(retainedDataMessage);
	        
	        // writing to a file
	        infoLog("-- Marshal. Generamos el archivo XML");
	        jaxbMarshaller.marshal(element, xmlGeneratedFile);
	        infoLog("-- Archivo XML creado correctamente");
		}
		catch(MarshalException e)
		{
			String throwableMsg = e.getMessage();
			
			if (e.getMessage() == null) { 
				
				throwableMsg = e.getLinkedException().getMessage();
				Throwable error = e.getCause(); 			// Mensaje de error
				String errMessage = error.toString();		// Mensaje de error convertido a string
				String fortype= "for type ";				// Se define la palabra a buscar
				int longituderror = fortype.length();		// Longitud de la palabra a buscar
				int indice = errMessage.indexOf(fortype);	// Posicion del string donde aparece "for type "
				int posicion2= indice+longituderror;		// Suma de posiciones
				
				/* Pasamos como parámetro Excepción la "LinkedException", ya que la MarshalException no contiene atributo Message */
				errorLog("-- El error es de tipo : " +errMessage.substring(posicion2), new Exception(e.getLinkedException()));
			} 
			else {
				errorLog(e.getMessage(), e);
			}
			throw new RdhiManagerException(throwableMsg);
		} catch (JAXBException e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (SAXException e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (RdhiException e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (FileNotFoundException e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (IOException e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (URISyntaxException e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}
	public Marshaller getMarshallerInstance(JAXBContext jaxbMarshallerContextInstance) throws RdhiManagerException {
		try {
			Utiles.log.infoLog("Creando Marshaller");
			Marshaller jaxbMarshaller = jaxbMarshallerContextInstance.createMarshaller();
			
			/**
			 * YA NO CONFIGURAMOS EL ESQUEMA EN EL MARSHALLER, YA QUE NO QUEREMOS QUE VALIDE PARA QUE GENERE EL XML
			 * SIN EL BLOQUE DE FIRMA.
			 * 
			 * AHORA TRAS HACER EL MARSHAL, INSERTAMOS LA FIRMA EN EL XML Y POSTERIORMENTE VALIDAMOS EL FICHERO CONTRA EL XSD.
			 */
			// setting a schema on the marshaller instance to activate validation against given XML schema
	        //Utiles.log.infoLog("utilities.RdhiJAXBContextSingleton -- Creamos la instancia al archivo XSD para su validacion");
			//jaxbMarshaller.setSchema(SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI).newSchema(new File(webContentPath.concat(jaxbSchemaLocation))));
	        	        
		    // output pretty printed
			jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
			
	        // writing header of a file
	        //jaxbMarshaller.setProperty(Marshaller.JAXB_NO_NAMESPACE_SCHEMA_LOCATION, "..\\RDHI\\JAXB\\xsdSources\\RetainedDataHeader.xsd");
	        jaxbMarshaller.setProperty(Marshaller.JAXB_SCHEMA_LOCATION, "http://www.w3.org/2001/XMLSchema http://www.w3.org/2001/XMLSchema-instance");
	        
	        jaxbMarshaller.setProperty("com.sun.xml.internal.bind.namespacePrefixMapper", new RdhiPrefixMapper());
	        Utiles.log.infoLog("Marshaller creado satisfactoriamente");
	        return jaxbMarshaller;
        } catch (PropertyException e) {
        	errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	public Unmarshaller getUnmarshallerInstance(JAXBContext jaxbUnmarshallerContextInstance) throws RdhiManagerException {
		try {
			return jaxbUnmarshallerContextInstance.createUnmarshaller();
		} catch (JAXBException e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	/**
	 * Metodo encargado de hacer la conversión de un archivo XML a objetos
	 * 
	 * @return
	 * @throws Exception 
	 */
	public RetainedDataMessage doUnmarshal(String sourceXmlPath) throws RdhiXmlTechnicalErrorException, RdhiManagerException, IOException
	{	
		File file = null;
		FileInputStream inputStream = null;
		RetainedDataMessage message = null;

		try 
		{
			infoLog("Haciendo unmarshal del fichero recibido: "+sourceXmlPath);
			
			file = new File(sourceXmlPath);

			//Usamos un inputStream para hacer unmarshal sobre el y que en caso de error no se quede bloqueado el fichero XML
			inputStream = new FileInputStream(file);
			
			/* Creamos una instancia de nuestro Singleton de tipo JAXBContext y 
			 * configuramos todas sus propiedades */
			/**/
			/* Singleton => la instancia a la clase se crea solo una vez, 
			 *              las demás veces se reutiliza la instancia que ya existe */
			JAXBContext jaxbContext = RdhiJAXBContextSingleton.getSingletonUnmarshallerInstance();
	        /* Accedemos al atributo "Unmarshaller" de nuestra clase (única) */
	        Unmarshaller jaxbUnmarshaller = getUnmarshallerInstance(jaxbContext);
			
			//Hacemos unmarshal del fichero
			JAXBElement<RetainedDataMessage> retainedDataMessage =(JAXBElement<RetainedDataMessage>) jaxbUnmarshaller.unmarshal(inputStream);
			message = retainedDataMessage.getValue();
				
			infoLog("Unmarshal CORRECTO del fichero: "+sourceXmlPath);
			
		} 
		catch(UnmarshalException e) 
		{
			String thrownExceptionMessage = e.getMessage();
			if (e.getMessage() == null) { 
				
				Throwable error = e.getCause(); 		// Mensaje de error
				String errMessage = error.toString();	// Mensaje de error convertido a string
				String fortype= "for type ";			// Se define la palabra a buscar
				int longituderror = fortype.length();		// Longitud de la palabra a buscar
				int indice = errMessage.indexOf(fortype);	// Posicion del string donde aparece "for type "
				int posicion2= indice+longituderror;		// Suma de posiciones
				
				thrownExceptionMessage = errMessage.substring(posicion2);
				errorLog("El error es de tipo : " +errMessage.substring(posicion2) ,new RdhiXmlTechnicalErrorException("El error es de tipo : " +errMessage.substring(posicion2))); 
				
			} else {
				errorLog("El error es : "+e.getCause(),new RdhiXmlTechnicalErrorException("El error es : "+e.getCause()));
			}		
			
			ErrorMessageMgr errorMessageMgr = new ErrorMessageMgr();
			
			//Si ocurre una excepcion en el marshal, generamos un ErrorMessage con el error tipo 3
			errorMessageMgr.generateErrorMessageBeforeUnmarshal(file, ErrorMessageConstants.RDHI_ERROR_CODE_03, e.getCause().toString());
			
			//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
			throw new RdhiXmlTechnicalErrorException(thrownExceptionMessage);
						
		} 
		catch (JAXBException e) 
		{
			Throwable linkedException = e.getLinkedException();
			errorLog(linkedException.getMessage(),e);
			
			//Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva el xml a la carpeta de "error"
			throw new RdhiManagerException(linkedException.getMessage(), e);
		} 
		catch (SAXException e) 
		{
			errorLog("El error es : "+e.getMessage(),e);
			
			//Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva el xml a la carpeta de "error"
			throw new RdhiManagerException(e.getMessage());
		}
		catch (RdhiXmlTechnicalErrorException e)
		{
			//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
			//Lanzamos hacia arriba la excepcion para en la clase PollerReception copiar el fichero a la carpeta de procesados
			throw e;
		}
		catch(Exception e)
		{
			errorLog("El error es : "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			//Liberamos el inputStream para que no se quede bloqueado el fichero
			if (null != inputStream)
				inputStream.close();
		}
			
		return message;
	}
}