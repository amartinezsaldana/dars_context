package es.dars.sigma.lecrim.interfaces.constraint.implement;

import es.dars.sigma.lecrim.interfaces.RequestConstraintsInterface;
import exceptions.HistoricalException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.AuthenticationInfo;
import generatedClasses.GenericSubscriberInfo;
import generatedClasses.IndividualInfo;
import generatedClasses.MessageRecord;
import generatedClasses.MsgSubscriber;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.TimeSpan;
import hibernateLecDaos.Lc015InFieldAuthInfDAO;
import utilities.Utiles;

public class LecConstraintsLC18Impl implements RequestConstraintsInterface {

	/**
	 * Obtenemos el valor del inputField para mapear el requestConstraint
	 */
	public RequestConstraints mapRequestConstraint(String startDate, String endDate, int inputFieldId)
			throws RdhiDAOException, HistoricalException, Exception {
		try {

			Lc015InFieldAuthInfDAO lecIFAuthDao = new Lc015InFieldAuthInfDAO();
			lecIFAuthDao.setLC015_LC019_ID(inputFieldId);
			lecIFAuthDao = (Lc015InFieldAuthInfDAO) lecIFAuthDao.SelectData(lecIFAuthDao);

			RequestConstraints requestConstraint = mapRequestConstraintsLC18(startDate, endDate,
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
	public RequestConstraints mapRequestConstraintsLC18(String startDate, String endDate, String countryCode,
			String dniNumber) throws RdhiManagerException {

		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		MessageRecord messageRecord = new MessageRecord();
		MsgSubscriber msgSubscriber = new MsgSubscriber();
		GenericSubscriberInfo genericSubscriberInfo = new GenericSubscriberInfo();
		IndividualInfo individualInfo = new IndividualInfo();
		AuthenticationInfo authenticationInfo = new AuthenticationInfo();

		try {
			// Recogemos la informacion del DNI del inputfieldBean
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			msgSubscriber.setValidity(timespan);

			authenticationInfo.setAuthenticationType(countryCode);
			authenticationInfo.setAuthenticationNumber(dniNumber);

			individualInfo.setAuthenticationInfo(authenticationInfo);
			genericSubscriberInfo.setIndividualInfo(individualInfo);
			msgSubscriber.setSubscriber(genericSubscriberInfo);
			messageRecord.setMsgSubscriber(msgSubscriber);
			retainedDataRecord.setMessageRecord(messageRecord);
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
