package es.dars.sigma.lecrim.interfaces.constraint.implement;

import es.dars.sigma.lecrim.interfaces.RequestConstraintsInterface;
import exceptions.HistoricalException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.NAServiceSubscription;
import generatedClasses.NAServiceSubscription.AllocatedDeviceIDs;
import generatedClasses.NetworkAccessRecord;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.TimeSpan;
import hibernateLecDaos.Lc011InFieldDAO;
import utilities.Utiles;

public class LecConstraintsLC16Impl implements RequestConstraintsInterface {

	/**
	 * Obtenemos el valor del inputField para mapear el requestConstraint
	 */
	public RequestConstraints mapRequestConstraint(String startDate, String endDate, int inputFieldId)
			throws RdhiDAOException, HistoricalException, Exception {
		try {

			Lc011InFieldDAO lecInFieldDao = new Lc011InFieldDAO();
			lecInFieldDao.setLC011_LC019_ID(inputFieldId);
			lecInFieldDao = (Lc011InFieldDAO) lecInFieldDao.SelectData(lecInFieldDao);

			RequestConstraints requestConstraint = mapRequestConstraintsLC16(startDate, endDate,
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
	public RequestConstraints mapRequestConstraintsLC16(String startDate, String endDate, String MACNumber)
			throws RdhiManagerException {

		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		NetworkAccessRecord networkAccessRecord = new NetworkAccessRecord();
		NAServiceSubscription naServiceSubscription = new NAServiceSubscription();
		AllocatedDeviceIDs allocatedDeviceId = new AllocatedDeviceIDs();

		try {
			// Recogemos la informacion del Input Field MAC deL InputFieldBean
			TimeSpan timespan = new TimeSpan();
			timespan.setStartTime(startDate);
			timespan.setEndTime(endDate);
			naServiceSubscription.setValidity(timespan);

			allocatedDeviceId.getNADeviceId().add(MACNumber);
			naServiceSubscription.setAllocatedDeviceIDs(allocatedDeviceId);
			networkAccessRecord.setNaServiceSubscription(naServiceSubscription);
			retainedDataRecord.setNetworkAccess(networkAccessRecord);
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
