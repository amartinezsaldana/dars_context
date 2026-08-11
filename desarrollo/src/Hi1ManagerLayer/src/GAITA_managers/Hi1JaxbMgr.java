package GAITA_managers;

import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import generatedHi1_GAITA_Classes.ObjectFactory;
import generatedHi1_GAITA_Classes.Request;

import java.io.File;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.MarshalException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

import org.xml.sax.SAXException;

import utilities.GAITAHi1JAXBContextSingleton;
import utilities.manager.AbstractMgr;

public class Hi1JaxbMgr extends AbstractMgr {

	/**
	 * Metodo encargado de generar el archivo XML de GAITA
	 */
	public void doMarshal(Request request , String filePath, String fileName) throws RdhiManagerException{
		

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
			//JAXBContext jaxbContext = WmsJAXBContextSingleton.getSingletonMarshallerInstance();
			JAXBContext jaxbContext = GAITAHi1JAXBContextSingleton.getSingletonMarshallerInstance();
	        /* Accedemos al atributo "Marshaller" de nuestra clase (única) */
	        Marshaller jaxbMarshaller = GAITAHi1JAXBContextSingleton.jaxbMarshaller;
	        
	        //El archivo como consta solo de un elemento raiz no hace falta definirlo
	        
	        // writing to a file
	        infoLog("-- Marshal. Generamos el archivo XML de GAITA");
	        jaxbMarshaller.marshal(request, xmlGeneratedFile);
	        infoLog("-- Archivo XML de GAITA creado correctamente");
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

	
}
