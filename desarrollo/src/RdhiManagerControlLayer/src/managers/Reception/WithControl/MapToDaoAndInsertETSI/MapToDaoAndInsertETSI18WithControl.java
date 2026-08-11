package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo18EmailDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo18DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI18WithControl {
	public MapToDaoAndInsertETSI18WithControl(File receivedFile,List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId) throws RdhiManagerException{
		MapToTipo18DAOWithControl mapToTipo18dao = new MapToTipo18DAOWithControl();
		List<Tipo18EmailDAO> liDaos18 = mapToTipo18dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos18.size(); i++) {
				//Insercion en BBDD
				liDaos18.get(i).setRESPONSE_ID(responseId);
				liDaos18.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
