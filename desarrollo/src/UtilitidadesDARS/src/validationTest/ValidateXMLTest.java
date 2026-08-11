package validationTest;

import java.io.FileInputStream;

import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Validator;

import org.xml.sax.SAXException;

import utilities.RdhiJAXBContextSingleton;

public class ValidateXMLTest {
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		try{
			String regularPath="C:/Users/DARS/Desktop/1/1-HIA/DGP03_TME_R1J01_000001_17_20140615165809_rqack.xml";

			RdhiJAXBContextSingleton.getSingletonValidatorInstance();
			Validator jaxbValidator = RdhiJAXBContextSingleton.jaxbValidator;
			//Creamos un streamSource con el fichero a firmar
			//Usamos FileInputStream para los paths con caracteres con eNe
			FileInputStream fis = new FileInputStream(regularPath);
			StreamSource streamSource = new StreamSource(fis);
			jaxbValidator.validate(streamSource);
			
			fis.close();
			
			System.out.print("correcto");
		}catch(SAXException e){
			System.out.print("incorrecto");
		}catch(Exception e){
			System.out.print("incorrecto");
		}finally{
		}
	}
}
