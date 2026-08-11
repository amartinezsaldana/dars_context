package es.dars.lecrim.managers;

import java.sql.Timestamp;
import java.util.HashMap;

import hibernateDaos.CountriesDAO;
import hibernateDaos.InputFieldTypesDAO;
import hibernateLecBeans.Lc019InFieldCoreBean;
import hibernateLecDaos.Lc011InFieldDAO;
import hibernateLecDaos.Lc012InFieldPhoneDAO;
import hibernateLecDaos.Lc013InFieldPaymentsDAO;
import hibernateLecDaos.Lc014InFieldIpPortDAO;
import hibernateLecDaos.Lc015InFieldAuthInfDAO;
import hibernateLecDaos.Lc016InFieldNumSerieDAO;
import hibernateLecDaos.Lc017InFieldCoordinatesDAO;
import hibernateLecDaos.Lc018InFieldNamesDAO;
import hibernateLecDaos.Lc019InFieldCoreDAO;
import net.sf.json.JSONObject;
import utilities.manager.AbstractMgr;

/**
 * Clase para gestianor los datos aportados de las peticiones de LECRIM.
 * 
 * @author fernando.carnero
 *
 */
public class LecInFieldsMgr extends AbstractMgr {

	/**
	 * Metodo para mapear un json en un hashmap para los input fields con los
	 * parametros obtenidos desde un record de frontEnd
	 * 
	 * @param reqData
	 * @return
	 * @throws Exception
	 */
	public HashMap<String, Object> mapInputToMap(JSONObject inputData) throws Exception {
		try {
			HashMap<String, Object> inputDataMap = new HashMap<>();

			inputDataMap.put("LC012_COUNTRY_ID", inputData.getLong("LC012_COUNTRY_ID"));
			inputDataMap.put("LC012_PHONE_NUMBER", inputData.getString("LC012_PHONE_NUMBER"));
			inputDataMap.put("NIE_COUNTRY", inputData.getString("NIE_COUNTRY"));
			inputDataMap.put("NIE", inputData.getString("NIE"));
			inputDataMap.put("PASSPORT_COUNTRY", inputData.getString("PASSPORT_COUNTRY"));
			inputDataMap.put("PASSPORT", inputData.getString("PASSPORT"));
			inputDataMap.put("DNI_COUNTRY", inputData.getString("DNI_COUNTRY"));
			inputDataMap.put("DNI", inputData.getString("DNI"));
			inputDataMap.put("IMEI", inputData.getString("IMEI"));
			inputDataMap.put("IMSI", inputData.getString("IMSI"));
			inputDataMap.put("MAC", inputData.getString("MAC"));
			inputDataMap.put("ICC", inputData.getString("ICC"));
			inputDataMap.put("EMAIL", inputData.getString("EMAIL"));
			inputDataMap.put("LC019_IF_TYPE_PK_ID", inputData.getLong("LC019_IF_TYPE_PK_ID"));

			return inputDataMap;

		} catch (Exception e) {
			infoErrorLog("Error al mapear un json " + inputData
					+ " en un hashmap para los input fields con los parámetros obtenidos desde un record de frontEnd :"
					+ e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo para recuperar los datos del pais
	 * 
	 * @param countryId
	 * @return
	 * @throws Exception
	 */
	public String getCountryCodeFromInput(int countryId) throws Exception {
		try {
			infoLog("Recuperamos los datos del país");
			CountriesDAO countryDao = new CountriesDAO();
			countryDao.setCOUNTRY_ID(countryId);
			countryDao.select(null, 0);
			infoLog("Datos del país recuperados con éxito");
			return countryDao.getCOUNTRY_CODE();

		} catch (Exception e) {
			infoErrorLog("Error al recuperar los datos del país:" + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo para insertar un dato aportado en la tabla de input core y en su tabla
	 * de input field correspondiente
	 * 
	 * @param inputTypeId
	 * @param lc003Id
	 * @param inputFieldData
	 * @throws Exception
	 */
	public void insertInputFieldByTypeId(long lc003Id, HashMap<String, Object> inputFieldData) throws Exception {
		try {
			// TODO buscar una forma de hacer mejor el parseo
			infoLog("Insertamos dato aportado en la tabla de input core y en su tabla de input field corespondiente");
			int inputTypeId = new Long((long) inputFieldData.get("LC019_IF_TYPE_PK_ID")).intValue();
			InputFieldTypesDAO inputTypeDao = new InputFieldTypesDAO();
			inputTypeDao.setIN_FIELD_TYPE_ID(inputTypeId);
			inputTypeDao.select(null, 0);

			// TODO FIXME pasar los literales a constantes
			switch (inputTypeId) {
			case 1: // Telefono fijo

				// long countryId = (long) inputFieldData.get("LC012_COUNTRY_CODE");
				long countryId = (long) inputFieldData.get("LC012_COUNTRY_ID");
				String phone = (String) inputFieldData.get("LC012_PHONE_NUMBER");
				insertCoreInputData(inputTypeId, lc003Id, "teléfono: " + phone, phone);
				insertInputFieldPhone(lc003Id, countryId, phone);

				break;

			case 2: // Telefono movil (MSISDN)

				// countryId = (long) inputFieldData.get("LC012_COUNTRY_CODE");
				countryId = (long) inputFieldData.get("LC012_COUNTRY_ID");
				phone = (String) inputFieldData.get("LC012_PHONE_NUMBER");
				insertCoreInputData(inputTypeId, lc003Id, "teléfono: " + phone, phone);
				insertInputFieldPhone(lc003Id, countryId, phone);

				break;

			case 3: // IMSI
				String imsi = (String) inputFieldData.get("IMSI");
				insertCoreInputData(inputTypeId, lc003Id, imsi, imsi);
				insertInputField(lc003Id, imsi);
				break;

			case 4: // IMEI

				String imei = (String) inputFieldData.get("IMEI");
				insertCoreInputData(inputTypeId, lc003Id, imei, imei);
				insertInputField(lc003Id, imei);
				break;

			case 5: // ICC

				String icc = (String) inputFieldData.get("ICC");
				insertCoreInputData(inputTypeId, lc003Id, icc, icc);
				insertInputField(lc003Id, icc);
				break;

			case 6: // DNI
				String dni = (String) inputFieldData.get("DNI");
				//int dniCountry = new Long((long) inputFieldData.get("DNI_COUNTRY")).intValue();
				int dniCountry = Integer.parseInt((String)inputFieldData.get("DNI_COUNTRY"));
				String dniCountryStr = getCountryCodeFromInput(dniCountry);

				insertCoreInputData(inputTypeId, lc003Id, dniCountryStr + "-" + "DNI: " + dni, dni);
				insertInputAuthInfo(lc003Id, dni, dniCountryStr + "-" + "DNI");
				break;

			case 8: // PASAPORTE
				String passport = (String) inputFieldData.get("PASSPORT");
				int passportCountry = Integer.parseInt((String)inputFieldData.get("PASSPORT_COUNTRY"));
				//int passportCountry = new Long((long) inputFieldData.get("PASSPORT")).intValue();
				String passportCountryStr = getCountryCodeFromInput(passportCountry);
				insertCoreInputData(inputTypeId, lc003Id, passportCountryStr + "-" + "PASAPORTE: " + passport,
						passport);

				insertInputAuthInfo(lc003Id, passport, passportCountryStr + "-" + "PASAPORTE");
				break;

			case 9: // NIE
				String nie = (String) inputFieldData.get("NIE");
				int nieCountry = Integer.parseInt((String)inputFieldData.get("NIE_COUNTRY"));
				//int nieCountry = new Long((long) inputFieldData.get("NIE-COUNTRY")).intValue();
				String nieCountryStr = getCountryCodeFromInput(nieCountry);

				insertCoreInputData(inputTypeId, lc003Id, nieCountry + "-" + "NIE: " + nie, nie);
				insertInputAuthInfo(lc003Id, nie, nieCountryStr + "-" + "NIE");
				break;

			case 19: // MAC

				String mac = (String) inputFieldData.get("MAC");
				insertCoreInputData(inputTypeId, lc003Id, "Dirección MAC: " + mac, mac);
				insertInputField(lc003Id, mac);
				break;

			case 20: // EMAIL

				String email = (String) inputFieldData.get("EMAIL");
				insertCoreInputData(inputTypeId, lc003Id, email, email);
				insertInputField(lc003Id, email);
				break;

			default:
				throw new Exception("Tipo de dato aportado no soportado por el sistema");
			}
		} catch (Exception e) {
			infoErrorLog(
					"Error al insertar un dato aportado en la tabla de input core y en su tabla de input field correspondiente: "
							+ e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo para insertar los datos en la tabla base de datos aportados
	 * 
	 * @return
	 * @throws Exception
	 */
	public long insertCoreInputData(long inputType, long lc003Id, String showValue, String filterValue)
			throws Exception {
		try {
			infoLog("Insertamos los datos en la tabla base de datos aportados");
			Lc019InFieldCoreDAO lc019Dao = new Lc019InFieldCoreDAO();

			lc019Dao.setLC019_IF_TYPE_PK_ID(inputType);
			lc019Dao.setLC019_LC003_ID(lc003Id);
			lc019Dao.setLC019_IN_FIELD_SHOW(showValue);
			lc019Dao.setLC019_IN_FIELD_VALUE(filterValue);

			infoLog("Datos insertados con éxito");
			return lc019Dao.insertObjectDDBB(lc019Dao.getInsertWithId());

		} catch (Exception e) {
			infoErrorLog("Error al insertar los datos en la tabla base de datos aportados: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo para insertar un inputField basico en BBDD
	 * 
	 * @param inFieldCoreId
	 * @param value
	 * @return
	 * @throws Exception
	 */
	public long insertInputField(long inFieldCoreId, String value) throws Exception {
		try {
			infoLog("Insertamos un inputField básico en BBDD");
			Lc011InFieldDAO inFieldDao = new Lc011InFieldDAO();
			inFieldDao.setLC011_LC019_ID(inFieldCoreId);
			inFieldDao.setLC011_VALUE(value);

			// return inFieldDao.InsertData();
			infoLog("Dato insertado con éxito");
			return inFieldDao.insertObjectDDBB(inFieldDao.getInsertWithId());
		} catch (Exception e) {
			infoErrorLog("Error al insertar un inputField básico en BBDD: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Método para insertar un inputField de tipo teléfono en BBDD
	 * 
	 * @param inFieldCoreId
	 * @param countryId
	 * @param phoneNumber
	 * @return
	 * @throws Exception
	 */
	public long insertInputFieldPhone(long inFieldCoreId, long countryId, String phoneNumber) throws Exception {
		try {
			infoLog("Insertamos un inputField de tipo teléfono en BBDD");
			Lc012InFieldPhoneDAO inFieldPhoneDao = new Lc012InFieldPhoneDAO();
			inFieldPhoneDao.setLC012_LC019_ID(inFieldCoreId);
			inFieldPhoneDao.setLC012_COUNTRY_ID(countryId);
			// TODO consultar con alvaro si tendremos el id o redundaremos el código.
			// inFieldPhoneDao.setLC012_COUNTRY_CODE();
			inFieldPhoneDao.setLC012_PHONE_NUMBER(phoneNumber);

			// return inFieldPhoneDao.InsertData();
			infoLog("Dato insertado con éxito");
			return inFieldPhoneDao.insertObjectDDBB(inFieldPhoneDao.getInsertWithId());
		} catch (Exception e) {
			infoErrorLog("Error al insertar un inputField de tipo teléfono en BBDD: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Método para insertar un inputField de tipo pago en BBDD
	 * 
	 * @param inFieldCoreId
	 * @param methodNum
	 * @param amount
	 * @param transDate
	 * @return
	 * @throws Exception
	 */
	public long insertInputFieldPayment(long inFieldCoreId, String methodNum, String amount, Timestamp transDate)
			throws Exception {
		try {
			infoLog("Insertamos un inputField de tipo pago en BBDD");
			Lc013InFieldPaymentsDAO inFieldPaymentDao = new Lc013InFieldPaymentsDAO();

			inFieldPaymentDao.setLC013_LC019_ID(inFieldCoreId);
			inFieldPaymentDao.setLC013_PAYMENT_METHOD_NUM(methodNum);
			inFieldPaymentDao.setLC013_PAYMENT_AMOUNT(amount);
			inFieldPaymentDao.setLC013_PAYMENT_DATE(transDate);

			// return inFieldPaymentDao.InsertData();
			infoLog("Dato insertado con éxito");
			return inFieldPaymentDao.insertObjectDDBB(inFieldPaymentDao.getInsertWithId());

		} catch (Exception e) {
			infoErrorLog("Error al insertar un inputField de tipo pago en BBDD: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Método para insertar un inputField de tipo IP + puerto en BBDD
	 * 
	 * @param inFieldCoreId
	 * @param ipV4
	 * @param ipV6
	 * @param ipText
	 * @param portNumber
	 * @param ipType
	 * @return
	 * @throws Exception
	 */
	public long insertInputIpPort(long inFieldCoreId, String ipV4, String ipV6, String ipText, long portNumber,
			long ipType) throws Exception {
		try {
			infoLog("Insertamos un inputField de tipo IP + puerto en BBDD");
			Lc014InFieldIpPortDAO inFieldIpPortDao = new Lc014InFieldIpPortDAO();
			inFieldIpPortDao.setLC014_LC019_ID(inFieldCoreId);
			inFieldIpPortDao.setLC014_IP_V4_BINARY_ADD(ipV4);
			inFieldIpPortDao.setLC014_IP_V6_BINARY_ADD(ipV6);
			inFieldIpPortDao.setLC014_IP_TEXT_ADD(ipText);
			inFieldIpPortDao.setLC014_PORT_NUMBER(portNumber);
			inFieldIpPortDao.setLC014_LC020_ID(ipType);

			// return inFieldIpPortDao.InsertData();
			infoLog("Dato insertado con éxito");
			return inFieldIpPortDao.insertObjectDDBB(inFieldIpPortDao.getInsertWithId());

		} catch (Exception e) {
			infoErrorLog("Error al insertar un inputField de tipo IP + puerto en BBDD: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Método para insertar un inputField de tipo pasaporte en BBDD
	 * 
	 * @param inFieldCoreId
	 * @param identifValue
	 * @param docType
	 * @return
	 * @throws Exception
	 */
	public long insertInputAuthInfo(long inFieldCoreId, String identifValue, String docType) throws Exception {
		try {
			infoLog("Insertamos un inputField de tipo pasaporte en BBDD");
			Lc015InFieldAuthInfDAO inFieldAuthDao = new Lc015InFieldAuthInfDAO();

			inFieldAuthDao.setLC015_LC019_ID(inFieldCoreId);
			inFieldAuthDao.setLC015_AUTH_INF_DOCUMENT(identifValue);
			inFieldAuthDao.setLC015_AUTH_INF_TYPE(docType);

			// return inFieldAuthDao.InsertData();
			infoLog("Dato insertado con éxito");
			return inFieldAuthDao.insertObjectDDBB(inFieldAuthDao.getInsertWithId());

		} catch (Exception e) {
			infoErrorLog("Error al insertar un inputField de tipo pasaporte en BBDD: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Método para insertar un inputField de tipo serialNumber en BBDD
	 * 
	 * @param inFieldCoreId
	 * @param typeDesc
	 * @param phoneDevice
	 * @param nationalPhone
	 * @param subscriber
	 * @return
	 * @throws Exception
	 */
	public long insertInputNumSerie(long inFieldCoreId, String typeDesc, String phoneDevice, String nationalPhone,
			String subscriber) throws Exception {
		try {
			infoLog("Insertamos un inputField de tipo serialNumber en BBDD");
			Lc016InFieldNumSerieDAO inFieldSerialNumberDao = new Lc016InFieldNumSerieDAO();
			inFieldSerialNumberDao.setLC016_LC019_ID(inFieldCoreId);
			// FIXME cambiar a una tabla de tipos?
			inFieldSerialNumberDao.setLC016_DEVICE_ID_TYPE(typeDesc);
			inFieldSerialNumberDao.setLC016_PHONE_DEVICE_ID(phoneDevice);
			inFieldSerialNumberDao.setLC016_NATIONAL_PHONE_DEVICE(nationalPhone);
			inFieldSerialNumberDao.setLC016_SUBSCRIBER_ID(subscriber);

			// return inFieldSerialNumberDao.InsertData();
			infoLog("Dato insertado con éxito");
			return inFieldSerialNumberDao.insertObjectDDBB(inFieldSerialNumberDao.getInsertWithId());

		} catch (Exception e) {
			infoErrorLog("Error al insertar un inputField de tipo serialNumber en BBDD: " + e.getMessage());
			throw (e);
		}
	}

	/**
	 * Método para insertar un inputField de tipo coordenadas en BBDD
	 * 
	 * @param inFieldCoreId
	 * @param latitude
	 * @param longitude
	 * @param mapDatum
	 * @param azimuth
	 * @return
	 * @throws Exception
	 */
	public long insertInputCoordinates(long inFieldCoreId, String latitude, String longitude, String mapDatum,
			String azimuth) throws Exception {
		// long id=0;
		try {
			infoLog("Insertamos un inputField de tipo coordenadas en BBDD");
			Lc017InFieldCoordinatesDAO inFieldCoordinatesDao = new Lc017InFieldCoordinatesDAO();
			inFieldCoordinatesDao.setLC017_LC019_ID(inFieldCoreId);
			inFieldCoordinatesDao.setLC017_LATITUDE(latitude);
			inFieldCoordinatesDao.setLC017_LONGITUDE(longitude);
			inFieldCoordinatesDao.setLC017_MAP_DATUM(mapDatum);
			inFieldCoordinatesDao.setLC017_AZIMUTH(azimuth);

			// return inFieldCoordinatesDao.InsertData();
			infoLog("Dato insertado con éxito");
			return inFieldCoordinatesDao.insertObjectDDBB(inFieldCoordinatesDao.getInsertWithId());

		} catch (Exception e) {
			infoErrorLog("Error al insertar un inputField de tipo coordenadas en BBDD: " + e.getMessage());
			throw (e);
		}
	}

	/**
	 * Método para insertar un inputField de tipo nombre en BBDD
	 * 
	 * @param inFieldCoreId
	 * @param salutation
	 * @param firstName
	 * @param midName
	 * @param surnamePrefix
	 * @param surname
	 * @param surnameSufix
	 * @param surname2Prefix
	 * @param surname2
	 * @param surname2Sufix
	 * @return
	 * @throws Exception
	 */
	public long insertInputNames(long inFieldCoreId, String salutation, String firstName, String midName,
			String surnamePrefix, String surname, String surnameSufix, String surname2Prefix, String surname2,
			String surname2Sufix) throws Exception {
		// long id=0;
		try {
			infoLog("Insertamos un inputField de tipo nombre en BBDD");
			Lc018InFieldNamesDAO inFieldNamesDao = new Lc018InFieldNamesDAO();
			inFieldNamesDao.setLC019_LC003_ID(inFieldCoreId);
			inFieldNamesDao.setLC018_SALUTATION(salutation);
			inFieldNamesDao.setLC018_FIRSTNAME(firstName);
			inFieldNamesDao.setLC018_MIDDLE_NAMES(midName);

			inFieldNamesDao.setLC018_SURNAME_PREFIX(surnamePrefix);
			inFieldNamesDao.setLC018_SECOND_SURNAME(surname);
			inFieldNamesDao.setLC018_SURNAME_SUFIX(surnameSufix);

			inFieldNamesDao.setLC018_SECOND_SURNAME_PREFIX(surname2Prefix);
			inFieldNamesDao.setLC018_SECOND_SURNAME(surname2);
			inFieldNamesDao.setLC018_SECOND_SURNAME_SUFFIX(surname2Sufix);

			// return inFieldNamesDao.InsertData();
			infoLog("Dato insertado con éxito");
			return inFieldNamesDao.insertObjectDDBB(inFieldNamesDao.getInsertWithId());

		} catch (Exception e) {
			infoErrorLog("Error al insertar un inputField de tipo nombre en BBDD: " + e.getMessage());
			throw (e);
		}
	}

	/*------------------------------------------*/

	/**
	 * Método para insertar un nuevo inputField en la tabla core para una nueva
	 * petición.
	 * 
	 * @param lecReqId
	 * @param inputValue
	 * @param formattedInput
	 * @param typeId
	 * @return
	 * @throws Exception
	 */
	public long insertInFieldCore(long lecReqId, String inputValue, String formattedInput, long typeId)
			throws Exception {
		// long id=0;
		try {
			Lc019InFieldCoreDAO inFieldCoreDao = new Lc019InFieldCoreDAO();
			inFieldCoreDao.setLC019_LC003_ID(lecReqId);
			inFieldCoreDao.setLC019_IN_FIELD_VALUE(inputValue);
			inFieldCoreDao.setLC019_IN_FIELD_SHOW(formattedInput);
			inFieldCoreDao.setLC019_IF_TYPE_PK_ID(typeId);

			// return inFieldCoreDao.InsertData();
			return inFieldCoreDao.insertObjectDDBB(inFieldCoreDao.getInsertWithId());

		} catch (Exception e) {
			infoErrorLog("Error al insertar un nuevo inputField en la tabla core para una nueva petición: "
					+ e.getMessage());
			throw e;
		}
	}
	
	
	/**
	 * Metodo que devuelve el inputFieldBean a partir del id de una peticion de Lecrim
	 * 
	 * @param lecReqId
	 * @return
	 * @throws Exception
	 */
	public Lc019InFieldCoreBean getInputFieldBeanById(long lecReqId) throws Exception{
		Lc019InFieldCoreBean lc019InFieldCoreBean = new Lc019InFieldCoreBean();
		Lc019InFieldCoreDAO lc019InFieldCoreDao = new Lc019InFieldCoreDAO();
		
		try {
			lc019InFieldCoreDao.setLC019_LC003_ID(lecReqId);
			lc019InFieldCoreBean = (Lc019InFieldCoreBean)lc019InFieldCoreDao.SelectData(lc019InFieldCoreBean);
			
			return lc019InFieldCoreBean;
		}
		catch(Exception e) {
			infoErrorLog("Error al recuperar el Input Field de la peticion de Lecrim " + lecReqId + ": " + e.getMessage());
			throw e;
		}
	}
}
