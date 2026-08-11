package es.dars.lecrim.managers;

import java.sql.Timestamp;

import hibernateLecDaos.Lc007HistoricalDAO;
import utilities.manager.AbstractMgr;

/**
 * Clase para gestionar las operaciones contra las tablas de historicos de la
 * BBDD Las excepciones de esta clase no se propagarán ya que en caso de
 * producirse un error al insertar un historico en la BBDD, no deberá
 * 
 * @author fernando.carnero
 *
 */
public class LecHistoricalMgr extends AbstractMgr {

	public void insertLecReqHistorical(long lecId, Timestamp actionDate, String additionalInfo, String user,
			long actionId) {

		try {
			Lc007HistoricalDAO lecReqHistoricalDao = new Lc007HistoricalDAO();

			// lecReqHistoricalDao.setLC007_ID(LC007_ID);
			lecReqHistoricalDao.setLC007_LC003_ID(lecId);
			lecReqHistoricalDao.setLC007_ACTION_DATE(actionDate);
			lecReqHistoricalDao.setLC007_ADDITIONAL_INFO(additionalInfo);
			lecReqHistoricalDao.setLC007_USER_ID(user);
			lecReqHistoricalDao.setLC007_LC008_ID(actionId);

			lecReqHistoricalDao.InsertData();

		} catch (Exception e) {
			/* Se ha producido un error al insertar el historico en la BBDD */
			/* FIXME - no propagar las excepciones, */
		}
	}

}
