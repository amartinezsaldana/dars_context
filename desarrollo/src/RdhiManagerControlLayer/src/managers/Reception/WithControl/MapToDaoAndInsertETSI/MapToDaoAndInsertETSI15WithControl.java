package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo15LocalizacionDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo15DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI15WithControl {
	public MapToDaoAndInsertETSI15WithControl(File receivedFile,List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId) throws RdhiManagerException{
		MapToTipo15DAOWithControl mapToTipo15dao = new MapToTipo15DAOWithControl();
		List<Tipo15LocalizacionDAO> liDaos15 = mapToTipo15dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos15.size(); i++) {
				//Insercion en BBDD
				liDaos15.get(i).setRESPONSE_ID(responseId);
				liDaos15.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
