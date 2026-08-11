package utilities;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Properties;

import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;

public class RdhiDigitalSignatureUtilities {
	
	/**
	 * Escribe un Document en un Transform.Result
	 * @param document
	 * @param pathFile
	 * @throws TransformerException
	 * @throws IOException 
	 */
	public static byte[] writeXMLWithTransformer(Document document) throws TransformerException, IOException
	{
		Transformer transformer = TransformerFactory.newInstance().newTransformer();
		//Usamos FileInputStream para los paths con caracteres con eNe
		ByteArrayOutputStream outputStream = null;
		try
		{
			//Creamos el objeto con el path hasta el fichero
			outputStream = new ByteArrayOutputStream();
			Result output = new StreamResult(outputStream);
			Source input = new DOMSource(document);
			transformer.transform(input, output);
			
			//Devolvemos los bytes del fichero firmado
			return outputStream.toByteArray();
		} finally {
			//cerramos para no bloquear el fichero
			//SIEMPRE tenemos que CERRAR EL FILEINPUTSTREAM para no dejar BLOQUEADO EL FICHERO
			if (outputStream != null)
				outputStream.close();
		}
		
	}

	/**
	 * <p>
	 * Escribe el documento a un flujo de salida. Este mÃ©todo es la exposiciÃ³n
	 * pÃºblica de un mÃ©todo de la libreria XMLSec de Apache.
	 * </p>
	 * 
	 * @param document
	 *            El documento a salvar
	 * @param outputStream
	 *            El flujo de salida path del fichero donde se quiere escribir.
	 * @param addPreamble
	 *            Si se desea aÃ±adir el preÃ¡mbulo de XML.
	 * @throws TransformerException 
	 * @throws IOException 
	 */
	public static byte[] saveDocumentToFile(Document document) throws TransformerException, IOException {
		return writeXMLWithTransformer(document);
	}
	
	/**
	 * M�todo que devuelve el valor de la propiedad, designada en @param propertyName,
	 * del fichero designado en @param propertyFileName.
	 * 
	 * @param propertyName
	 * @param propertyFileName
	 * @return
	 * @throws FileNotFoundException
	 * @throws IOException
	 * @throws Exception
	 */
	public static String getPropertyValue(String propertyName, String propertyFileName) throws FileNotFoundException, IOException, Exception
	{
		Properties props = new Properties();
		String propertyValue = null;
		try{
			props.load(RdhiDigitalSignatureUtilities.class.getResourceAsStream("/"+propertyFileName));
	        propertyValue = props.getProperty(propertyName);
	        //Ticket: 0002544
	        propertyValue = propertyValue.trim();
		}
		catch(FileNotFoundException e)
    	{
    		Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
    	}
    	catch(IOException e)
    	{
    		Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
    	}
    	catch(Exception e)
    	{
    		Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
    	}
        
        
        return propertyValue;
	}

}
