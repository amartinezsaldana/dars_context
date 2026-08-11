package main;

import hibernateBeans.Hi1RequestsBean;
import hibernateDaos.Hi1RequestsDAO;

import java.util.Date;
import java.util.Vector;

import managers.hi1.Hi1WarrantModuleMgr;
import utilities.AbstractRunnableMgr;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.Hi1Constants;
import customBeans.CustomHi1PeriodicalCloserBean;
import customDaos.CustomHi1PeriodicalCloserDAO;
import customDaos.CustomHi1RequestsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;

public class Hi1PeriodicTaskRunnable extends AbstractRunnableMgr {

	public Hi1PeriodicTaskRunnable(String keyMapExecutor) {
		super(keyMapExecutor);
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public void startTask() {
		try {
			Date date = new Date();
			String todayDate = Utiles.formatDatetoGeneralizedTimeRDHI(date);

			/*Recuperamos los datos de las peticiones que no estan en estado cerrado o no han sido borradas.*/
			CustomHi1PeriodicalCloserDAO customHi1PeriodicalCloser = new CustomHi1PeriodicalCloserDAO();					
			String queryNotClosed = customHi1PeriodicalCloser.getSelectDistinctFromCloser(todayDate);
			Vector<CustomHi1PeriodicalCloserBean> listabeans1 = customHi1PeriodicalCloser.getVectorBeans(queryNotClosed, 0);

			//Comprobamos si hay peticiones que no han sido cerradas
			String liid = null;
			for(int i=0; i<listabeans1.size() && !isShutingDown() ;i++){
				CustomHi1PeriodicalCloserBean bean1 = listabeans1.get(i);
				//Recuperamos el LIID del registro
				liid = bean1.getLIID();
				//Si la peticion de intervencion es un CESE
				if (bean1.getHI1_FILE_TYPE_ID() == Hi1Constants.HI1_FILE_TYPE_CESSATION_CODE){

					CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();
					Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
					//Recuperamos todas las peticiones que tengan el LIID obtenido en la query anterior
					String queryGetIlcRequests = customHi1ReqDao.getSelectFromLiid(liid);
					Vector<Hi1RequestsBean> listabeans2 = hi1ReqDao.getVectorBeans(queryGetIlcRequests, 0);

					for(Hi1RequestsBean hi1bean2 : listabeans2){
						//Cerramos todas las peticiones que impliquen el LIID
						//Pasamos el FLAG_CLOSER = 1
						//Actualizamos el MODIFICATION_DATE
						int hi1ReqPkId = hi1bean2.getHI1_REQUEST_PK_ID();
						String query6 = customHi1PeriodicalCloser.getUpdateCesesFromCloser(todayDate, hi1ReqPkId);
						customHi1PeriodicalCloser.getBeanObject(query6, 0);
					}

				}
				//Si la petición de intervencion es una PRORROGA o es un ALTA
				else if (bean1.getHI1_FILE_TYPE_ID() == Hi1Constants.HI1_FILE_TYPE_EXTENSION_CODE 
						|| bean1.getHI1_FILE_TYPE_ID() == Hi1Constants.HI1_FILE_TYPE_REQUEST_CODE){
					//Hacemos query de si hay prorrogas pendientes
					String queryGetProrrogas = customHi1PeriodicalCloser.getProrrogasPosteriores(liid, bean1.getCREATION_DATE(), todayDate);
					Vector<CustomHi1PeriodicalCloserBean> listabeans2 = customHi1PeriodicalCloser.getVectorBeans(queryGetProrrogas, 0);

					if (listabeans2.size() == 0){
						//Cerramos todo lo que tenga que ver con el LIID (Altas Prorrogas y Ceses)
						CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();
						Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
						String query5 = customHi1ReqDao.getSelectFromLiid(liid);
						Vector<Hi1RequestsBean> listabeans5 = hi1ReqDao.getVectorBeans(query5, 0);					

						for (Hi1RequestsBean hi1bean5 : listabeans5){
							int hi1ReqPkId = hi1bean5.getHI1_REQUEST_PK_ID();
							//String query3 = customHi1PeriodicalCloser.getUpdateProrrogasFromCloser(todayDate, hi1ReqPkId);
							
							// Arreglo urgente Periodical Closer 
							String query3 = "UPDATE HI1_REQUESTS " +
									" SET HI_STATE_ID = '" + Constants.CLOSED_EXPIRATION + "', FLAG_CLOSER = 1, MODIFICATION_DATE = '" + Utiles.formatDatetoGeneralizedTimeRDHI(new Date()) + "' " +
									" WHERE HI1_REQUEST_PK_ID = '" + hi1ReqPkId + "' AND HI_STATE_ID IN (7,11)";
							//**************************************
							
							customHi1PeriodicalCloser.getBeanObject(query3, 0);
						}

					} else {
						CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();
						String query4 = customHi1ReqDao.getSelectFromLiidEndDate(liid, todayDate);
						Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
						Vector<Hi1RequestsBean> listabeans4 = hi1ReqDao.getVectorBeans(query4, 0);

						//Seleccionamos aquellas HI1s del LIID que su fecha sea anterior al dia de hoy y ponemos el FLAG_CLOSER a 1
						for (Hi1RequestsBean hi1bean4 : listabeans4){
							int hi1ReqPkId = hi1bean4.getHI1_REQUEST_PK_ID();
							String query3 = customHi1PeriodicalCloser.getUpdateFlagCloser(hi1ReqPkId);
							customHi1PeriodicalCloser.getBeanObject(query3, 0);
						}							
					}							
				}
				
				/*Comprobamos si debemos pasar el mandamiento a estado tramitado, teniendo en cuenta las peticiones enviadas, confirmadas, cerradas...*/
				Hi1RequestsDAO hi1Dao = new Hi1RequestsDAO();
				hi1Dao.setHI1_REQUEST_PK_ID(bean1.getHI1_REQUEST_PK_ID());
				hi1Dao.select(null, 0);
				Hi1WarrantModuleMgr hi1WarrantMgr = new Hi1WarrantModuleMgr();
				hi1WarrantMgr.updateWarrantFromRequestClosed(hi1Dao.getWARRANT_ID());
				
			}	
			//			}

			/*Ahora, vamos a mirar si tenemos peticiones en estado "CERRADO POR EXPIRACION" para cerrar*/
			CustomHi1PeriodicalCloserDAO custHi1PerDAO = new CustomHi1PeriodicalCloserDAO();
			Date dateToday = new Date();
			int daysToAdd = Integer.parseInt(Utiles.readConfig("hi1CloserCheckDays"));
			//Ponemos -x para restarle x dias a la fecha de hoy, en funcion de lo configurado en el configuration.properties
			Date dateAWeek = Utiles.addDaysToDate(dateToday, -daysToAdd);		
			String fechaFinal = Utiles.formatDatetoGeneralizedTimeRDHI(dateAWeek);	
			String queryWeek = custHi1PerDAO.getSelectDistinctAfterWeek(fechaFinal);
			Vector<CustomHi1PeriodicalCloserBean> listabeans7 = custHi1PerDAO.getVectorBeans(queryWeek, 0);	

			//Recorremos el array de las peticiones que nos devuelve y modificamos su estado
			for(CustomHi1PeriodicalCloserBean bean7 : listabeans7){
				int hi1PkId = bean7.getHI1_REQUEST_PK_ID();
				String query3 = customHi1PeriodicalCloser.getUpdateHiStateAfterWeek(hi1PkId);
				customHi1PeriodicalCloser.getBeanObject(query3, 0);
			}
			
		} catch (RdhiException e) {
			Utiles.logError.errorLog(Hi1PeriodicTaskRunnable.class, e.getMessage(), e);
			//e.printStackTrace();
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(Hi1PeriodicTaskRunnable.class, e.getMessage(), e);
			//e.printStackTrace();
		}catch (Exception e) {
			Utiles.logError.errorLog(Hi1PeriodicTaskRunnable.class, e.getMessage(), e);
		}catch (Throwable t) {
			Utiles.logError.errorLog(Hi1PeriodicTaskRunnable.class, t.getMessage(), (Exception)t);
		}
	}
}
