package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo02TitularYMsisdnDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo02DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI02WithControl {
	public MapToDaoAndInsertETSI02WithControl(File receivedFile, List<ResponseRecord> responseRecordList, int ctrlSequenceId , int responseId) throws RdhiManagerException{
		MapToTipo02DAOWithControl mapToTipo02dao = new MapToTipo02DAOWithControl();
		List<Tipo02TitularYMsisdnDAO> liDaos2 = mapToTipo02dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos2.size(); i++) {
				//Insercion en BBDD
				liDaos2.get(i).setRESPONSE_ID(responseId);
				liDaos2.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
