package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo01TitularTelefoniaDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo01DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI01WithControl {
	public MapToDaoAndInsertETSI01WithControl(File receivedFile, List<ResponseRecord> responseRecordList, int ctrlSequenceId , int responseId) throws RdhiManagerException{
		MapToTipo01DAOWithControl mapToTipo01dao = new MapToTipo01DAOWithControl();
		List<Tipo01TitularTelefoniaDAO> liDaos1 = mapToTipo01dao.mapDAOFromResponse(responseRecordList);
		
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos1.size(); i++) {
				//Insercion en BBDD
				liDaos1.get(i).setRESPONSE_ID(responseId);
				liDaos1.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}