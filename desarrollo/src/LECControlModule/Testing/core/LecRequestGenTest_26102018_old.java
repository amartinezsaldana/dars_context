package core;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Calendar;
import java.util.Date;

import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Validator;

import org.apache.commons.lang.StringUtils;
import org.junit.Before;
import org.junit.Test;
import org.xml.sax.SAXException;

import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC01Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC02Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC03Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC04Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC05Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC06Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC07Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC08Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC09Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC10Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC11Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC12Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC13Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC14Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC15Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC16Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC17Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC18Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC19Impl;
import es.dars.sigma.lecrim.interfaces.constraint.implement.LecConstraintsLC20Impl;
import generatedClasses.AdditionalAttachment;
import generatedClasses.CourtInformation;
import generatedClasses.FurtherInformation;
import generatedClasses.NationalRequestParameters;
import generatedClasses.RDHWarrant;
import generatedClasses.RequestConstraints;
import generatedClasses.RequestID;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;
import generatedClasses.RetainedDataPayload;
import managers.xml.LecXmlGenerationMgr;
import managers.xml.XmlClassMappingMgr;
import utilities.RdhiJAXBContextSingleton;
import utilities.Utiles;
import utilities.constants.XmlFileConstants;

public class LecRequestGenTest_26102018_old {

	private static LecXmlGenerationMgr lecXmlMgr = new LecXmlGenerationMgr();
	private static XmlClassMappingMgr xmlMapMgr = new XmlClassMappingMgr();

	private static RDHWarrant rdhWarr;
	private static CourtInformation courtInf;
	private static RequestID reqId;
	private static AdditionalAttachment additionAtt;
	private static NationalRequestParameters nationalReqParams;
	private static RetainedDataHeader retDataHead;
	private static RetainedDataPayload retPayload;
	private static RetainedDataMessage retDataMsg;

	private static RequestConstraints reqParams;

	private static String outFilePath = "E:/SIGMA/RUTAS/LECRIM/lecGeneration/";
	private static String inFilePath = "E:/SIGMA/RUTAS/LECRIM/lecReception/";


	/**Variables para las fechas**/
	private static String startDate;
	private static String endDate;
	private static String todayDate;
	//	private static String dateToMiliSec;
	private static String dateToSec;


	/***PARAMETROS***/
	//Prioridad
	private String requestPriority;
	//Organizacion de prueba
	private String leaOrg;
	private String cspAlias;

	private String courtCode;
	private String courtType;
	private String courtNumber;

	//Tipo de procedimiento
	private String procedureType;
	private String year;
	private String fullYear;
	private String procedureNumber;

	private String countryCode;
	private String townCode; 
	private String provinceCode;			


	/*Delivery points*/
	String deliveryPointHIA = null;
	String deliveryPointHIB = null;

	Integer generalSeq;
	/******/

	/******DEFINICION DE RUTAS DE FICHEROS*******/
	private String warrantFileName = "MandamientoJudicial.pdf";
	private byte[] warrantAttFileContent;
	private static String warrantFilePath = "E:/SIGMA/";

	@Before
	/**
	 * Método para incializar los datos necesarios
	 */
	public void getInitializeData(){
		try{

			System.out.println("Inicializamos los datos para generar el fichero XML de prueba");

			//Partimos del ID los ultimos ficheros de vodafone
			generalSeq = 202;

			Calendar todayCalendar = Calendar.getInstance();			
			Date date = todayCalendar.getTime();

			/**TODO mover a un metodo a parte*/
			Calendar startDateCalendar = Calendar.getInstance();
			Calendar endDateCalendar = Calendar.getInstance();

			//El dia 1 del calendar empeiza en el 00
			startDateCalendar.set(2018, 00, 03, 00, 00, 00);
			endDateCalendar.set(2018, 00, 03, 23, 59, 59);

			Date startDateFormated = startDateCalendar.getTime();
			Date endDateFormated = endDateCalendar.getTime();

			//dateToMiliSec = Utiles.formatDateToMil(date);
			dateToSec = Utiles.formatDateToSecLec(date);
			todayDate = Utiles.formatDatetoGeneralizedTimeRDHI(date);			
			startDate = Utiles.formatDatetoGeneralizedTimeRDHI(startDateFormated);
			endDate = Utiles.formatDatetoGeneralizedTimeRDHI(endDateFormated);
			/*************************************/

			/*TODO inicializar el adjunto y añadir bytes de datos*/
			additionAtt = new AdditionalAttachment();

			//Prioridad
			requestPriority = "1";
			//Organizacion de prueba
			//leaOrg = "LEA01";
			leaOrg = "DGGC3";
			cspAlias = "VOD";

			/*courtCode = "8888888888" ;//LECRIM
			courtType = "88"; // LECRIM
			courtNumber = "88";*/

			courtCode = "8888891888" ;//LECRIM
			courtType = "91"; //LECRIM
			courtNumber = "888";			

			//Tipo de procedimiento
			procedureType = "LECRIM";
			year = "18";
			fullYear = "2018";
			procedureNumber = "procLec01/"+fullYear;

			countryCode= "ES"; //ESPAÑA;
			townCode = "88888"; //LECRIM
			provinceCode = "88"; //LECRIM			

			warrantAttFileContent = readFileByInputStream(new FileInputStream(warrantFilePath+warrantFileName));

			/*Delivery points*/
			deliveryPointHIA = null;
			deliveryPointHIB = null;

		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}

	/***************************** GENERACION DE TODAS LAS PETICIONES DE LECRIM *******************************************/
	@Test
	/** LC01.Titular por MSISDN y rango de fechas
	 * Método para generar una petición de lecrim de tipo LC01 (basada en R1A02)
	 */
	public void generateXmlLC01(){
		try{

			String catalogReqCode = "LC01";
			//String mobileNumber = "34639639639";
			String mobileNumber = "34606000001";

			/*** national requests params ****/
			String service = "rdTelephony" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null;
			String queryTypeValue = "normalQuery"; //valor de queryType

			LecConstraintsLC01Impl lc01Mgr = new LecConstraintsLC01Impl();
			reqParams = lc01Mgr.mapRequestConstraintsLC01(startDate, endDate, mobileNumber) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}

	@Test
	/** LC02. Titular por TELEFONO FIJO y rango de fechas
	 * Método para generar una petición de lecrim de tipo LC02 (basada en R1A01)
	 */
	public void generateXmlLC02(){
		try{

			String catalogReqCode = "LC02";
			//String phoneNumber = "34911911911";
			String phoneNumber = "34917000001";
			/*** national requests params ****/
			String service = "rdTelephony" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null;
			String queryTypeValue = "normalQuery"; //valor de queryType

			LecConstraintsLC02Impl lc02Mgr = new LecConstraintsLC02Impl();
			reqParams = lc02Mgr.mapRequestConstraintsLC02(startDate, endDate, phoneNumber) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}

	@Test
	/** LC03.Titular por ICC y rango de fechas
	 * Método para generar una petición de lecrim de tipo LC03 (basada en R1A05)
	 */
	public void generateXmlLC03(){
		try{

			String catalogReqCode = "LC03";
			String ICCNumber = "893104106543789307";
			/*** national requests params ****/
			String service = "rdTelephony" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null;
			String queryTypeValue = "normalQuery"; //valor de queryType

			LecConstraintsLC03Impl lc03Mgr = new LecConstraintsLC03Impl();
			reqParams = lc03Mgr.mapRequestConstraintsLC03(startDate, endDate, ICCNumber) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}


	@Test 
	/** LC04. Titular por IMSI y rango de fechas
	 * Método para generar una petición de lecrim de tipo LC04 (basada en R1A03)
	 */
	public void generateXmlLC04(){
		try{

			String catalogReqCode = "LC04";
			//String IMSI = "1111222233334444";
			String IMSI = "214019810000001";
			/*** national requests params ****/
			String service = "rdTelephony" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null;
			String queryTypeValue = "normalQuery"; //valor de queryType

			LecConstraintsLC04Impl lc04Mgr = new LecConstraintsLC04Impl();
			reqParams = lc04Mgr.mapRequestConstraintsLC04(startDate, endDate, IMSI) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}


	@Test
	/** LC05. IMSI POR MSISDN y rango de fechas
	 * Método para generar una petición de lecrim de tipo LC05
	 */
	public void generateXmlLC05(){
		try{

			String catalogReqCode = "LC05";
			//String mobileNumber = "34639639639";
			String mobileNumber = "34606000001";
			/*** national requests params ****/
			String service = "rdTelephony" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null;
			String queryTypeValue = "normalQuery"; //valor de queryType

			LecConstraintsLC05Impl lc05Mgr = new LecConstraintsLC05Impl();
			reqParams = lc05Mgr.mapRequestConstraintsLC05(startDate, endDate, mobileNumber) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}


	@Test
	/** LC06. [MSISDN] por [IMEI]  y rango de fechas
	 * Método para generar una petición de lecrim de tipo LC05 (basada en R1A06)
	 */
	public void generateXmlLC06(){
		try{

			String catalogReqCode = "LC06";
			//String IMEI = "1111222233334444";
			String IMEI = "34101100000001";
			/*** national requests params ****/
			String service = "rdTelephony" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null;
			String queryTypeValue = "normalQuery"; //valor de queryType

			LecConstraintsLC06Impl lc06Mgr = new LecConstraintsLC06Impl();
			reqParams = lc06Mgr.mapRequestConstraintsLC06(startDate, endDate, IMEI) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}




	@Test
	/** LC07. Titular por [MSISDN] asociados a un [IMEI] y rango de fechas
	 * Método para generar una petición de lecrim de tipo LC05 (basada en R1A06)
	 */
	public void generateXmlLC07(){
		try{

			String catalogReqCode = "LC07";
			//String IMEI = "1111222233334444";			
			String IMEI = "34101100000001";
			/*** national requests params ****/
			String service = "rdTelephony" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null; //naConnections
			String queryTypeValue = "normalQuery"; //valor de queryType

			LecConstraintsLC07Impl lc07Mgr = new LecConstraintsLC07Impl();
			reqParams = lc07Mgr.mapRequestConstraintsLC07(startDate, endDate, IMEI) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}


	@Test
	/** LC08. IMEI por MSISDN  y rango de fechas
	 * Método para generar una petición de lecrim de tipo LC08
	 */
	public void generateXmlLC08(){
		try{
			String catalogReqCode = "LC08";
			//String mobileNumber = "34639639639";
			String mobileNumber = "34606000001";
			/*** national requests params ****/
			String service = "rdTelephony" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null;
			String queryTypeValue = "normalQuery"; //valor de queryType			

			LecConstraintsLC08Impl lc08Mgr = new LecConstraintsLC08Impl();
			reqParams = lc08Mgr.mapRequestConstraintsLC08(startDate, endDate, mobileNumber) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}



	@Test
	/** LC09. IMEI por MSISDN con abonados y rango de fechas
	 * Método para generar una petición de lecrim de tipo LC09
	 */
	public void generateXmlLC09(){
		try{

			String catalogReqCode = "LC09";
			//String mobileNumber = "34639639639";
			String mobileNumber = "34606000001";
			/*** national requests params ****/
			String service = "rdTelephony" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null;
			String queryTypeValue = "normalQuery"; //valor de queryType			

			LecConstraintsLC09Impl lc09Mgr = new LecConstraintsLC09Impl();
			reqParams = lc09Mgr.mapRequestConstraintsLC09(startDate, endDate, mobileNumber) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}



	@Test
	/** LC10. LINEAS MOVILES por DNI y rango de fechas
	 * Método para generar una petición de lecrim de tipo LC10
	 */
	public void generateXmlLC10(){
		try{

			String catalogReqCode = "LC10";
			//String DNI = "11111111H";
			String DNI = "10763908T";
			String DNICountryCode = "ES-DNI";
			/*** national requests params ****/
			String service = "rdTelephony" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null; 
			String queryTypeValue = "normalQuery"; //valor de queryType			

			LecConstraintsLC10Impl lc10Mgr = new LecConstraintsLC10Impl();
			reqParams = lc10Mgr.mapRequestConstraintsLC10(startDate, endDate, DNICountryCode, DNI) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}



	@Test
	/** LC11. LINEAS FIJAS por DNI y rango de fechas 
	 * Método para generar una petición de lecrim de tipo LC11
	 */
	public void generateXmlLC11(){
		try{

			String catalogReqCode = "LC11";
			//String DNI = "11111111H";
			String DNI = "10763908T";
			String DNICountryCode = "ES-DNI";
			/*** national requests params ****/
			String service = "rdTelephony" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null; //FIXME deberia ser IMEI??
			String queryTypeValue = "normalQuery"; //valor de queryType			

			LecConstraintsLC11Impl lc11Mgr = new LecConstraintsLC11Impl();
			reqParams = lc11Mgr.mapRequestConstraintsLC11(startDate, endDate, DNICountryCode, DNI) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}



	@Test
	/** LC12. LINEAS MOVILES por NIE y rango de fechas  
	 * Método para generar una petición de lecrim de tipo LC12
	 */
	public void generateXmlLC12(){
		try{

			String catalogReqCode = "LC12";
			//String NIE = "Y4578603F";
			String NIE = "X1234567P";
			String NIECountryCode = "ES-NIE";
			/*** national requests params ****/
			String service = "rdTelephony" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null; //FIXME deberia ser IMEI??
			String queryTypeValue = "normalQuery"; //valor de queryType			

			LecConstraintsLC12Impl lc12Mgr = new LecConstraintsLC12Impl();
			reqParams = lc12Mgr.mapRequestConstraintsLC12(startDate, endDate, NIECountryCode, NIE) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}



	@Test
	/** LC13. LINEAS FIJAS por NIE y rango de fechas   
	 * Método para generar una petición de lecrim de tipo LC13
	 */
	public void generateXmlLC13(){
		try{

			String catalogReqCode = "LC13";
			//String NIE = "Y4578603F";
			String NIE = "X1234567P";
			String NIECountryCode = "ES-NIE";
			/*** national requests params ****/
			String service = "rdTelephony" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null; //FIXME deberia ser IMEI??
			String queryTypeValue = "normalQuery"; //valor de queryType			

			LecConstraintsLC13Impl lc13Mgr = new LecConstraintsLC13Impl();
			reqParams = lc13Mgr.mapRequestConstraintsLC13(startDate, endDate, NIECountryCode, NIE) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}


	@Test
	/** LC14. LINEAS MOVILES por PASAPORTE y rango de fechas  
	 * Método para generar una petición de lecrim de tipo LC14
	 */
	public void generateXmlLC14(){
		try{

			String catalogReqCode = "LC14";
			//String passPort = "11111111F";
			String passPort = "A91147959";
			String passPortCountryCode = "ES-PASAPORTE";
			/*** national requests params ****/
			String service = "rdTelephony" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null; //FIXME deberia ser IMEI??
			String queryTypeValue = "normalQuery"; //valor de queryType			

			LecConstraintsLC14Impl lc14Mgr = new LecConstraintsLC14Impl();
			reqParams = lc14Mgr.mapRequestConstraintsLC14(startDate, endDate, passPortCountryCode, passPort) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}


	@Test
	/** LC15. LINEAS FIJAS por PASAPORTE y rango de fechas
	 * Método para generar una petición de lecrim de tipo LC15
	 */
	public void generateXmlLC15(){
		try{

			String catalogReqCode = "LC15";
			//String passPort = "11111111F";
			String passPort = "A91147959";
			String passPortCountryCode = "ES-PASAPORTE";
			/*** national requests params ****/
			String service = "rdTelephony" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null;
			String queryTypeValue = "normalQuery"; //valor de queryType			

			LecConstraintsLC15Impl lc15Mgr = new LecConstraintsLC15Impl();
			reqParams = lc15Mgr.mapRequestConstraintsLC15(startDate, endDate, passPortCountryCode, passPort) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}


	@Test
	/** LC16. Titular por MAC y rango de fechas
	 * Método para generar una petición de lecrim de tipo LC05 (basada en R1A06)
	 */
	public void generateXmlLC16(){
		try{

			String catalogReqCode = "LC16";
			//String MAC = "11:22:33:44:55:66";
			String MAC = "11:11:11:11:11:11";
			/*** national requests params ****/
			String service = "rdNetworkAccess" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null; //naConnections
			String queryTypeValue = "normalQuery"; //valor de queryType

			LecConstraintsLC16Impl lc16Mgr = new LecConstraintsLC16Impl();
			reqParams = lc16Mgr.mapRequestConstraintsLC16(startDate, endDate, MAC) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}



	@Test
	/** LC17. Titular por EMAIL y rango de fechas
	 * Método para generar una petición de lecrim de tipo LC17
	 */
	public void generateXmlLC17(){
		try{
			String catalogReqCode = "LC17";
			//String email = "email@prueba.test";
			String email = "test@vodafone.es";
			/*** national requests params ****/
			String service = "rdEmail" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null; //FIXME deberia ser IMEI??
			String queryTypeValue = "normalQuery"; //valor de queryType			

			LecConstraintsLC17Impl lc17Mgr = new LecConstraintsLC17Impl();
			reqParams = lc17Mgr.mapRequestConstraintsLC17(startDate, endDate, email) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}



	@Test
	/** LC18. Solicitud de dirección de correo por DNI y rango de fechas 
	 * Método para generar una petición de lecrim de tipo LC18
	 */
	public void generateXmlLC18(){
		try{
			String catalogReqCode = "LC18";
			//String DNI = "11111111H";
			String DNI = "10763908T";
			String DNICountryCode = "ES-DNI";
			/*** national requests params ****/
			String service = "rdEmail" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null; 
			String queryTypeValue = "particularResponseEmail"; //valor de queryType			

			LecConstraintsLC18Impl lc18Mgr = new LecConstraintsLC18Impl();
			reqParams = lc18Mgr.mapRequestConstraintsLC18(startDate, endDate, DNICountryCode, DNI) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}



	@Test
	/** LC19. Solicitud de dirección de correo por NIE y rango de fechas  
	 * Método para generar una petición de lecrim de tipo LC19
	 */
	public void generateXmlLC19(){
		try{

			String catalogReqCode = "LC19";
			//String NIE = "Y4578603F";
			String NIE = "X1234567P";
			String NIECountryCode = "ES-NIE";
			/*** national requests params ****/
			String service = "rdEmail" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null; 
			String queryTypeValue = "particularResponseEmail"; //valor de queryType			

			LecConstraintsLC19Impl lc19Mgr = new LecConstraintsLC19Impl();
			reqParams = lc19Mgr.mapRequestConstraintsLC19(startDate, endDate, NIECountryCode, NIE) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}



	@Test
	/** LC20. Solicitud de dirección de correo por PASAPORTE y rango de fechas  
	 * Método para generar una petición de lecrim de tipo LC20
	 */
	public void generateXmlLC20(){
		try{

			String catalogReqCode = "LC20";
			//String passPort = "11111111F";
			String passPort = "A91147959";
			String passPortCountryCode = "ES-PASAPORTE";
			/*** national requests params ****/
			String service = "rdTelephony" ;//Valor del servicio 
			String dataCategory = "subscriberData"; //valor de dataCategorie
			String requestType = null; //FIXME deberia ser IMEI??
			String queryTypeValue = "particularResponseEmail"; //valor de queryType			

			LecConstraintsLC20Impl lc20Mgr = new LecConstraintsLC20Impl();
			reqParams = lc20Mgr.mapRequestConstraintsLC20(startDate, endDate, passPortCountryCode, passPort) ;
			generateLecRqmsgXml(catalogReqCode, reqParams, service, dataCategory, requestType, queryTypeValue, generalSeq);

			System.out.println("finalizada correctamente la prueba para el tipo: "+catalogReqCode);
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error: ");
			e.printStackTrace();
		}
	}


	/*************************************************************************************/


	/**
	 * Funcion core para la generación del XML
	 * @param catalogReqCode
	 * @throws Exception
	 */
	private void generateLecRqmsgXml(String catalogReqCode, RequestConstraints reqConstraints, String serviceValue, String dataCategoryValue, String reqFieldType, String queryTypeValue, Integer initialSeq) throws Exception{	

		String reqNumberSeq = StringUtils.leftPad(initialSeq.toString() , 6, '0');
		//String beforeReqNumberSeq = StringUtils.leftPad(initialSeq.toString() , 6, '0');

		//Ejemplo lecNumber -> GCAI1_VOD_LLC01_000001_18_20180611125328_rqmsg
		String requestNumber = leaOrg+"_"+cspAlias+"_"+"L"+catalogReqCode+"_"+reqNumberSeq+"_"+year;
		//String beforeNumber = leaOrg+"_"+cspAlias+"_"+catalogReqCode+"_"+beforeNumberSeq+"_"+year;
		//Ejemplo  <rdhWarrantID> -> GCAI1_18_0000181
		String warrantIdXml = leaOrg+"_"+year+"_"+"0000001";

		reqId = xmlMapMgr.mapRequestIDParams(countryCode, leaOrg, requestNumber);
		rdhWarr = xmlMapMgr.mapRDHWarrantParams(warrantAttFileContent, warrantFileName, todayDate, warrantIdXml);
		//rdhWarr = xmlMapMgr.mapRDHWarrantParams(null, null, todayDate, warrantIdXml);
		courtInf = xmlMapMgr.mapCourtInformationParams(courtCode, courtNumber, courtType, provinceCode, townCode, procedureType, procedureNumber);

		//Mapeamos los daots correspondientes del before RequestId		
		//RequestID beforeRequestId = xmlMapMgr.mapRequestIDParams(countryCode, leaOrg, beforeNumber);
		RequestID beforeRequestId = new RequestID();

		nationalReqParams = xmlMapMgr.mapNationalRequestParams(serviceValue, dataCategoryValue, reqFieldType, queryTypeValue, deliveryPointHIA, countryCode, additionAtt, beforeRequestId);

		/*RequestID , String, String , RDHWarrant , CourtInformation , String */
		retDataHead = xmlMapMgr.mapRetainedDataHeader(reqId, cspAlias, todayDate, rdhWarr, courtInf, null);
		/**********************************************/
		retPayload = xmlMapMgr.mapRetainedDataPayLoad(requestPriority, deliveryPointHIB, nationalReqParams, reqConstraints);
		/**********************************************/
		retDataMsg = xmlMapMgr.mapRetainedDataMessage("0.1", retDataHead, retPayload);	


		//String fileName = requestNumber+"_"+dateToMiliSec+"_"+"rqmsg"+".xml";
		String fileName = requestNumber+"_"+dateToSec+"_"+"rqmsg"+".xml";
		String filePath = outFilePath;
		lecXmlMgr.generateXmlOnPath(retDataMsg, fileName, filePath);

	}


	/**
	 * Método para leer los ficheros de la ruta correspondiente
	 * @param stream
	 * @return
	 */
	private static byte[] readFileByInputStream(InputStream stream) 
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
			System.out.println("Error en Utiles lecRequestGen al usar la funcion readFile -- "+ e.getMessage());
		}
		return baos.toByteArray();
	}




	@Test
	/**
	 * Método para listar todos los ficheros de una ruta y procesar solo los que sean XML
	 */
	public void validateAllFiles(){
		String recepFile = "";
		try{

			File testDirectory = new File(inFilePath);
			File[] files = testDirectory.listFiles();
			for (File file : files) {
				if ( (file.isDirectory() == false) && (file.getAbsolutePath().endsWith(".xml") )) {		
					recepFile = file.getName();
					receptionLecFile(recepFile);
				}			
			}
		}catch(SAXException e){
			System.out.println("K.O -> se ha producido el error al validar el fichero: "+ recepFile);
			e.printStackTrace();
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error al validar el fichero: "+ recepFile);
			e.printStackTrace();
		}
	}


	/**
	 * Método para procesar y validar ficheros XML de LECRIM recibidos en una ruta
	 */
	public void receptionLecFile(String fileName)throws Exception{

		String completePath = inFilePath + fileName;
		FileInputStream fis = null;

		System.out.println("Procedemos a la validación del fichero recibidio: "+ completePath);

		RdhiJAXBContextSingleton.getSingletonValidatorInstance();
		Validator jaxbValidator = RdhiJAXBContextSingleton.jaxbValidator;

		fis = new FileInputStream(completePath);
		StreamSource streamSource = new StreamSource(fis);
		jaxbValidator.validate(streamSource);

		System.out.println("Fichero: "+ completePath +"  correctamente validado contra el .XSD");

		String[] splitter = fileName.split("_");

		if(splitter.length> 6) {
			if(splitter[6].equalsIgnoreCase("rpmsg.xml")) {
				generateACK(fileName, inFilePath);
			}
			else {
				System.out.println("Fichero: "+ completePath +"  es un fichero ack");
			}
		}else {
			System.out.println("Fichero: "+ completePath +"  no es válido");
		}
		//Generamos el fichero ack a partir del fichero recibido.
		//generateACK(fileName, inFilePath);
	}



	/**
	 * Método para generar un ACK de prueba
	 * @param fileName
	 * @throws Exception
	 */
	private void generateACK(String fileName, String filePath) throws Exception{

		String ackFileName;
		String ackfilePath = "E:/SIGMA/RUTAS/LECRIM/lecAckGeneration/";

		/*Reemplazamos el nombre del fichero*/
		String[] splitter= fileName.split("_");
		String requestNumber = splitter[0]+"_"+splitter[1]+"_"+splitter[2]+"_"+splitter[3]+"_"+splitter[4];

		ackFileName = requestNumber+"_"+dateToSec+"_"+"rpack"+".xml";

		//Rutas del fichero recibido
		System.out.println("Obtenemos el RetainedDataHeader del fichero rpMsg recibido: "+ filePath+ fileName);
		RetainedDataMessage responseMsg = lecXmlMgr.getRetainedDataMessageFromFile(fileName, filePath);
		//Rutas donde generar el ack
		lecXmlMgr.generateResponseAcknowledgementXml(responseMsg.getRetainedDataHeader(), true, ackfilePath, ackFileName);
		System.out.println("Generado correctamente el ack "+ ackfilePath+ ackFileName);
	}


	/*TODO*/
	private void fileNameIsValid(String fileName) throws Exception{

	}


	/*Generación de error Msg*/
	@Test
	public void generateErrorMsg() throws Exception{

		String errMsgFileName = "fichero sin inicializar";

		try{
			String errMsgFilePath = "E:/SIGMA/RUTAS/LECRIM/lecErrMsgGeneration/";

			/*Reemplazamos el nombre del fichero*/
			String requestNumber = leaOrg+"_"+cspAlias+"_"+"L"+"LC01"+"_"+"000001"+"_"+year;		
			errMsgFileName = requestNumber+"_"+dateToSec+XmlFileConstants.RDHI_SUFFIX_ERROR_MESSAGE_FILE;

			reqId = xmlMapMgr.mapRequestIDParams(countryCode, leaOrg, requestNumber);
			RetainedDataHeader retainedDataHeader = retDataHead = xmlMapMgr.mapRetainedDataHeader(reqId, cspAlias, todayDate, rdhWarr, courtInf, null);

			FurtherInformation err = new FurtherInformation();
			err.setInformation("Error de prueba JUNIT");
			err.setContactInformation("DARS");

			lecXmlMgr.generateErrorMessageXml(retainedDataHeader, err, errMsgFileName, errMsgFilePath);
			System.out.println("Generado correctamente el errorMsg "+ errMsgFilePath+ errMsgFileName);

		}catch(SAXException e){
			System.out.println("K.O -> se ha producido el error al validar el fichero: "+ errMsgFileName);
			e.printStackTrace();
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error al validar el fichero: "+ errMsgFileName);
			e.printStackTrace();
		}
	}

	/**
	 * 
	 * @throws Exception
	 */
	@Test
	public void generateCancelMsg() throws Exception{

		String cancelMsgFileName = "fichero sin inicializar";

		try{
			String cancelMsgFilePath = "E:/SIGMA/RUTAS/LECRIM/lecCancelMsgGeneration/";

			/*Reemplazamos el nombre del fichero*/
			String requestNumber = leaOrg+"_"+cspAlias+"_"+"L"+"LC01"+"_"+"000001"+"_"+year;		
			cancelMsgFileName = requestNumber+"_"+dateToSec+XmlFileConstants.RDHI_SUFFIX_CANCEL_MESSAGE_FILE;


			reqId = xmlMapMgr.mapRequestIDParams(countryCode, leaOrg, requestNumber);
			RetainedDataHeader retainedDataHeader = xmlMapMgr.mapRetainedDataHeader(reqId, cspAlias, todayDate, rdhWarr, courtInf, null);		

			RetainedDataPayload retainedDataPayload = new RetainedDataPayload();

			retainedDataPayload = xmlMapMgr.mapRetainedDataPayLoadCancel();

			lecXmlMgr.generateCancelXml(retainedDataHeader,  retainedDataPayload,  cancelMsgFileName, cancelMsgFilePath);
			System.out.println("Generado correctamente el errorMsg "+ cancelMsgFilePath+ cancelMsgFileName);

		}catch(SAXException e){
			System.out.println("K.O -> se ha producido el error al validar el fichero: "+ cancelMsgFileName);
			e.printStackTrace();
		}catch(Exception e){
			System.out.println("K.O -> se ha producido el error al validar el fichero: "+ cancelMsgFileName);
			e.printStackTrace();
		}
	}



	/**
	 * Método para crear un XML a partir de los datos de la BBDD
	 * @throws Exception
	 */
	@Test
	public void generateXMLFromDB()throws Exception{

		try{
			LecXmlGenerationMgr lecMgr = new LecXmlGenerationMgr();
			retDataMsg = lecMgr.mapJaxBDataFromDB(39811);

			String fileName = retDataMsg.getRetainedDataHeader().getRequestID().getRequestNumber()+"_"+dateToSec+"_"+"rqmsg"+".xml";
			String filePath = outFilePath;

			lecXmlMgr.generateXmlOnPath(retDataMsg, fileName, filePath);

		}catch(Exception e){
			e.printStackTrace();
		}catch(Throwable thre) {
			thre.printStackTrace();
		}
	}


}
