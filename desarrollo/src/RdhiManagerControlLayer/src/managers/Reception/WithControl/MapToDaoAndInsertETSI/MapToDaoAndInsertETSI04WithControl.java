package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo04PukDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo04DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI04WithControl {
	public MapToDaoAndInsertETSI04WithControl(File receivedFile, List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId) throws RdhiManagerException{
		MapToTipo04DAOWithControl mapToTipo04dao = new MapToTipo04DAOWithControl();
		List<Tipo04PukDAO> liDaos4 = mapToTipo04dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos4.size(); i++) {
				//Insercion en BBDD
				liDaos4.get(i).setRESPONSE_ID(responseId);
				liDaos4.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
