package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo20TraficoInEmailDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo20DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI20WithControl {
	public MapToDaoAndInsertETSI20WithControl(File receivedFile,List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId) throws RdhiManagerException{
		MapToTipo20DAOWithControl mapToTipo20dao = new MapToTipo20DAOWithControl();
		List<Tipo20TraficoInEmailDAO> liDaos20 = mapToTipo20dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos20.size(); i++) {
				//Insercion en BBDD
				liDaos20.get(i).setRESPONSE_ID(responseId);
				liDaos20.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
