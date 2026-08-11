package es.dars.sigma.lecrim.interfaces.constraint.implement;

import utilities.Utiles;
import es.dars.sigma.lecrim.interfaces.RequestConstraintsInterface;
import exceptions.HistoricalException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.SubscribedTelephonyServices;
import generatedClasses.SubscribedTelephonyServices.IMEI;
import hibernateLecDaos.Lc011InFieldDAO;
import generatedClasses.TelephonyRecord;
import generatedClasses.TelephonySubscriber;
import generatedClasses.TimeSpan;

public class LecConstraintsLC06Impl implements RequestConstraintsInterface {

	/**
	 * Obtenemos el valor del inputField para mapear el requestConstraint
	 */
	public RequestConstraints mapRequestConstraint(String startDate, String endDate, int inputFieldId)
			throws RdhiDAOException, HistoricalException, Exception {
		try {

			Lc011InFieldDAO lecInFieldDao = new Lc011InFieldDAO();
			lecInFieldDao.setLC011_LC019_ID(inputFieldId);
			lecInFieldDao = (Lc011InFieldDAO) lecInFieldDao.SelectData(lecInFieldDao);

			RequestConstraints requestConstraint = mapRequestConstraintsLC06(startDate, endDate,
					lecInFieldDao.getLC011_VALUE());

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
	public RequestConstraints mapRequestConstraintsLC06(String startDate, String endDate, String imeiValue)
			throws RdhiManagerException {

		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		TelephonyRecord telephonyRecord = new TelephonyRecord();
		TelephonySubscriber telephonySubscriber = new TelephonySubscriber();
		TelephonySubscriber.SubscribedTelephonyServices TPhone_subscribedTelephonyServices = new TelephonySubscriber.SubscribedTelephonyServices();
		SubscribedTelephonyServices subscribedTelephonyServices = new SubscribedTelephonyServices();
		IMEI imeiSequence = new IMEI();

		try {
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);

			imeiSequence.getIMEI().add(imeiValue);

			subscribedTelephonyServices.setIMEI(imeiSequence);
			subscribedTelephonyServices.setTimeSpan(timespan);

			TPhone_subscribedTelephonyServices.getSubscribedTelephonyServices().add(subscribedTelephonyServices);

			telephonySubscriber.setSubscribedTelephonyServices(TPhone_subscribedTelephonyServices);

			telephonyRecord.setTelephonySubscriber(telephonySubscriber);

			retainedDataRecord.setTelephonyRecord(telephonyRecord);

			requestConstraints.setEquals(retainedDataRecord);

		} catch (Exception e) {
			Utiles.log.infoErrorLog(
					"Error al generar el bloque requestParameters del XML a partir de los parámetros recibidos: "
							+ e.getMessage());
			throw e;
		}

		return requestConstraints;

	}

}
