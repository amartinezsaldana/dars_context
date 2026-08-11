package es.dars.sigma.lecrim.interfaces.constraint.implement;

import es.dars.sigma.lecrim.interfaces.RequestConstraintsInterface;
import exceptions.HistoricalException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.SubscribedTelephonyServices;
import generatedClasses.SubscribedTelephonyServices.RegisteredNumbers;
import generatedClasses.TelephonyRecord;
import generatedClasses.TelephonySubscriber;
import generatedClasses.TimeSpan;
import hibernateLecDaos.Lc012InFieldPhoneDAO;
import utilities.Utiles;

public class LecConstraintsLC02Impl implements RequestConstraintsInterface {

	/**
	 * Obtenemos el valor del inputField para mapear el requestConstraint
	 */
	public RequestConstraints mapRequestConstraint(String startDate, String endDate, int inputFieldId)
			throws RdhiDAOException, HistoricalException, Exception {
		try {

			Lc012InFieldPhoneDAO lecIFPhone = new Lc012InFieldPhoneDAO();
			lecIFPhone.setLC012_LC019_ID(inputFieldId);
			lecIFPhone = (Lc012InFieldPhoneDAO) lecIFPhone.SelectData(lecIFPhone);

			RequestConstraints requestConstraint = mapRequestConstraintsLC02(startDate, endDate,
					lecIFPhone.getLC012_PHONE_NUMBER());

			return requestConstraint;
		} catch (Exception e) {
			Utiles.log.infoErrorLog(
					"Error al obtener el valor del inputField para mapear el requestConstraint: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de los
	 * parametros recibidos
	 * 
	 * @param startDate
	 * @param endDate
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints mapRequestConstraintsLC02(String startDate, String endDate, String phoneNumber)
			throws RdhiManagerException {

		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		TelephonyRecord telephonyRecord = new TelephonyRecord();
		TelephonySubscriber telephonySubscriber = new TelephonySubscriber();
		TelephonySubscriber.SubscribedTelephonyServices TPhone_subscribedTelephonyServices = new TelephonySubscriber.SubscribedTelephonyServices();
		SubscribedTelephonyServices subscribedTelephonyServices = new SubscribedTelephonyServices();
		RegisteredNumbers registeredNumbers = new RegisteredNumbers();

		try {
			// Recogemos la informacion del Input Field MSISDN deL InputFieldBean
			registeredNumbers.getPartyNumber().add(phoneNumber);

			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);

			subscribedTelephonyServices.setRegisteredNumbers(registeredNumbers);
			subscribedTelephonyServices.setTimeSpan(timespan);

			TPhone_subscribedTelephonyServices.getSubscribedTelephonyServices().add(subscribedTelephonyServices);
			telephonySubscriber.setSubscribedTelephonyServices(TPhone_subscribedTelephonyServices);

			telephonyRecord.setTelephonySubscriber(telephonySubscriber);

			retainedDataRecord.setTelephonyRecord(telephonyRecord);

			requestConstraints.setEquals(retainedDataRecord);

		} catch (Exception e) {
			Utiles.log.infoErrorLog(
					"Error al generar el bloque requestParameters del XML partir de los parámetros recibidos: "
							+ e.getMessage());
			throw e;
		}

		return requestConstraints;

	}

}
