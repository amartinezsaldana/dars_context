package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo21TraficoOutEmailDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo21DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI21WithControl {
	public MapToDaoAndInsertETSI21WithControl(File receivedFile,List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId) throws RdhiManagerException{
		MapToTipo21DAOWithControl mapToTipo21dao = new MapToTipo21DAOWithControl();
		List<Tipo21TraficoOutEmailDAO> liDaos21 = mapToTipo21dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos21.size(); i++) {
				//Insercion en BBDD
				liDaos21.get(i).setRESPONSE_ID(responseId);
				liDaos21.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
