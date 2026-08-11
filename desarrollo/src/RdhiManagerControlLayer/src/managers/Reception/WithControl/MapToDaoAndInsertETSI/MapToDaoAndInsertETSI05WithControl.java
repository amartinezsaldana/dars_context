package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo05MsisdnDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo05DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI05WithControl {
	public MapToDaoAndInsertETSI05WithControl(File receivedFile,List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId) throws RdhiManagerException{
		MapToTipo05DAOWithControl mapToTipo05dao = new MapToTipo05DAOWithControl();
		List<Tipo05MsisdnDAO> liDaos5 = mapToTipo05dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos5.size(); i++) {
				//Insercion en BBDD
				liDaos5.get(i).setRESPONSE_ID(responseId);
				liDaos5.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}