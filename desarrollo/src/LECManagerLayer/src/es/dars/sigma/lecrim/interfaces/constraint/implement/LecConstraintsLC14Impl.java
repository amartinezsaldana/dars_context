package es.dars.sigma.lecrim.interfaces.constraint.implement;

import es.dars.sigma.lecrim.interfaces.RequestConstraintsInterface;
import exceptions.HistoricalException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.AuthenticationInfo;
import generatedClasses.GenericSubscriberInfo;
import generatedClasses.IndividualInfo;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.SubscribedTelephonyServices;
import generatedClasses.TelephonyRecord;
import generatedClasses.TelephonySubscriber;
import generatedClasses.TimeSpan;
import hibernateLecDaos.Lc015InFieldAuthInfDAO;
import utilities.Utiles;

public class LecConstraintsLC14Impl implements RequestConstraintsInterface {

	/**
	 * Obtenemos el valor del inputField para mapear el requestConstraint
	 */
	public RequestConstraints mapRequestConstraint(String startDate, String endDate, int inputFieldId)
			throws RdhiDAOException, HistoricalException, Exception {
		try {

			Lc015InFieldAuthInfDAO lecIFAuthDao = new Lc015InFieldAuthInfDAO();
			lecIFAuthDao.setLC015_LC019_ID(inputFieldId);
			lecIFAuthDao = (Lc015InFieldAuthInfDAO) lecIFAuthDao.SelectData(lecIFAuthDao);

			RequestConstraints requestConstraint = mapRequestConstraintsLC14(startDate, endDate,
					lecIFAuthDao.getLC015_AUTH_INF_TYPE(), lecIFAuthDao.getLC015_AUTH_INF_DOCUMENT());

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
	public RequestConstraints mapRequestConstraintsLC14(String startDate, String endDate, String passPortCountryCode,
			String passPort) throws RdhiManagerException {

		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		TelephonyRecord telephonyRecord = new TelephonyRecord();
		TelephonySubscriber telephonySubscriber = new TelephonySubscriber();
		TelephonySubscriber.SubscribedTelephonyServices TPhone_subscribedTelephonyServices = new TelephonySubscriber.SubscribedTelephonyServices();
		SubscribedTelephonyServices subscribedTelephonyServices = new SubscribedTelephonyServices();
		AuthenticationInfo authenticationInfo = new AuthenticationInfo();
		GenericSubscriberInfo genericSubscriberInfo = new GenericSubscriberInfo();
		IndividualInfo individualInfo = new IndividualInfo();

		try {
			// Recogemos la informacion del PASAPORTE
			authenticationInfo.setAuthenticationType(passPortCountryCode);
			authenticationInfo.setAuthenticationNumber(passPort);

			individualInfo.setAuthenticationInfo(authenticationInfo);

			genericSubscriberInfo.setIndividualInfo(individualInfo);

			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);

			subscribedTelephonyServices.setTimeSpan(timespan);

			TPhone_subscribedTelephonyServices.getSubscribedTelephonyServices().add(subscribedTelephonyServices);

			telephonySubscriber.setSubscribedTelephonyServices(TPhone_subscribedTelephonyServices);
			telephonySubscriber.setGenericSubscriberInfo(genericSubscriberInfo);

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
