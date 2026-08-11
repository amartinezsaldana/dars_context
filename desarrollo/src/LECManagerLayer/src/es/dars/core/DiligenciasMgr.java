package es.dars.core;

import java.util.Calendar;
import java.util.Date;

import hibernateDaos.AdHierarchyNodesDAO;
import hibernateDaos.CourtTypesDAO;
import hibernateDaos.CourtsDAO;
import hibernateDaos.ProcedureTypesDAO;
import hibernateDaos.TownsDAO;
import hibernateLecBeans.Lc001DiligenciasBean;
import hibernateLecDaos.Lc001DiligenciasDAO;
import hibernateLecDaos.custom.CustomLc001DiligenciasDAO;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class DiligenciasMgr extends AbstractMgr {

	/**
	 * Método para insertar una nueva diligencia en la tabla LC001
	 * 
	 * @param diligenciaCode
	 * @param year
	 * @param groupId
	 * @return
	 * @throws Exception
	 */
	public long insertDiligencia(String diligenciaCode, int year, int hNodeId, int diligenciaTypeId) throws Exception {

		Lc001DiligenciasDAO lecDiligDao = new Lc001DiligenciasDAO();

		long id = 0;
		try {
			infoLog("Insertamos nueva diligencia previa en BBDD");
			lecDiligDao.setLC001_DIL_PREV_CODE(diligenciaCode);
			lecDiligDao.setLC001_YEAR(year);
			lecDiligDao.setLC001_AD_H_NODE_ID(hNodeId);
			lecDiligDao.setLC001_CREATION_DATE(new Date());
			lecDiligDao.setLC001_LC024_ID(diligenciaTypeId);

			id = lecDiligDao.InsertData();
			infoLog("Nueva diligencia previa insertada en BBDD con éxito");

			return id;
		} catch (Exception e) {
			infoErrorLog("Error al insertar una nueva diligencia previa en BBDD: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Metodo para crear una nueva diligencia en caso de que no haya alguna
	 * existente en BBDD con los mismos valores.
	 * 
	 * @param courtId
	 * @param procedureTypeId
	 * @param procedureNumber
	 * @param ADHNodeId
	 * @param diligenciaTypeId
	 * @return
	 * @throws Exception
	 */
	public long createDiligencia(int courtId, int procedureTypeId, String procedureNumber, int ADHNodeId,
			int diligenciaTypeId) throws Exception {

		long diligenciaId = 0;

		try {
			infoLog("Creamos nueva diligencia previa");
			Lc001DiligenciasDAO lc001Dao = new Lc001DiligenciasDAO();
			Lc001DiligenciasBean lc001Bean = new Lc001DiligenciasBean();
			CustomLc001DiligenciasDAO customLc001Dao = new CustomLc001DiligenciasDAO();

			/**
			 * TODO refactorizar la clase tras definir como deberia agruparse la
			 * funcionalidad de los Daos
			 */
			CourtsDAO courtDao = new CourtsDAO();
			CourtTypesDAO courtDaoType = new CourtTypesDAO();
			TownsDAO townDao = new TownsDAO();
			ProcedureTypesDAO procTypesDao = new ProcedureTypesDAO();

			courtDao.setCOURT_ID(courtId);
			courtDao.select(null, 0);

			courtDaoType.setCOURT_TYPE_ID(courtDao.getCOURT_TYPE_ID());
			courtDaoType.select(null, 0);

			townDao.setTOWN_ID(courtDao.getTOWN_ID());
			townDao.select(null, 0);

			procTypesDao.setPROCEDURE_TYPE_ID(procedureTypeId);
			procTypesDao.select(null, 0);
			/*** TODO refactorizacion *****/

			AdHierarchyNodesDAO adHNodeDao = new AdHierarchyNodesDAO();
			adHNodeDao.setAD_H_NODE_PK_ID(ADHNodeId);
			adHNodeDao.select(null, 0);

			// TODOS LOS ENTORNOS comprobamos si existe alguna diligencia previa con el
			// mismo nombre en cualquier año.
			String auxDiligCodeWithouYear = formatDiligenciaCode(adHNodeDao.getCOD_H_NODE_STR(), "%%",
					procTypesDao.getPROCEDURE_TYPES_INITIALS(), procedureNumber, townDao.getTOWN_CODE_XML(),
					courtDao.getCOURT_NUMBER(), courtDaoType.getCOURT_INITIALS());
			lc001Dao.setLC001_AD_H_NODE_ID(ADHNodeId);
			lc001Dao.setLC001_DIL_PREV_CODE(auxDiligCodeWithouYear);
			lc001Bean = (Lc001DiligenciasBean) lc001Dao.selectObjectFromDAO(customLc001Dao.getSelectExistingDilig(),
					lc001Bean);

			// Comprobamos si existe una diligencia previa igual en BBDD
			if (lc001Bean.getLC001_ID() != 0) {
				diligenciaId = lc001Bean.getLC001_ID();
			}
			// Si no hemos encontrado ningun registro, creamos una diligencia nueva.
			else {
				int year = Calendar.getInstance().get(Calendar.YEAR);
				String yearStr = String.valueOf(year).substring(2, 4);
				String diligenciaCode = formatDiligenciaCode(adHNodeDao.getCOD_H_NODE_STR(), yearStr,
						procTypesDao.getPROCEDURE_TYPES_INITIALS(), procedureNumber, townDao.getTOWN_CODE_XML(),
						courtDao.getCOURT_NUMBER(), courtDaoType.getCOURT_INITIALS());
				diligenciaId = insertDiligencia(diligenciaCode, year, ADHNodeId, diligenciaTypeId);
			}
		} catch (Exception e) {
			infoErrorLog("Error al generar la cadena de la diligencia previa: " + e.getMessage());
			throw e;
		}

		return diligenciaId;

	}

	/**
	 * Método para formatear la cadena de la diligencia con los valores obtenidos
	 * como parametro
	 * 
	 * @param userGroup
	 * @param year
	 * @param procedureTypeInitials
	 * @param procedureNumber
	 * @param townCodeXml
	 * @param courtNumber
	 * @param courtInitials
	 * @return
	 */
	public String formatDiligenciaCode(String userGroup, String year, String procedureTypeInitials,
			String procedureNumber, String townCodeXml, String courtNumber, String courtInitials) {
		try {
			infoLog("Formateamos la cadena de la diligencia");
			String diligCode = userGroup + "_" + year + "_" + courtInitials + "_" + courtNumber + "_" + townCodeXml
					+ "_" + procedureTypeInitials + "_" + procedureNumber;
			return diligCode;
		} catch (Exception e) {
			infoErrorLog("Error al formatear la cadena de la diligencia: " + e.getMessage());
			throw e;
		}
	}
}
