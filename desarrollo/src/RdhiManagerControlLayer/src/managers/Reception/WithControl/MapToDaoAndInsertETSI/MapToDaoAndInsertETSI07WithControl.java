package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo07FactYPagoDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo07DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI07WithControl {
	public MapToDaoAndInsertETSI07WithControl(File receivedFile, List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId) throws RdhiManagerException{
		MapToTipo07DAOWithControl mapToTipo07dao = new MapToTipo07DAOWithControl();
		List<Tipo07FactYPagoDAO> liDaos7 = mapToTipo07dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos7.size(); i++) {
				//Insercion en BBDD
				liDaos7.get(i).setRESPONSE_ID(responseId);
				liDaos7.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
