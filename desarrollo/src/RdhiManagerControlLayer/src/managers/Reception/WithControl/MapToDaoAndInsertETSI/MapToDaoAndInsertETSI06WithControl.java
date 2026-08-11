package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo06EstadoLineaDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo06DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI06WithControl {
	public MapToDaoAndInsertETSI06WithControl(File receivedFile,List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId) throws RdhiManagerException{
		MapToTipo06DAOWithControl mapToTipo06dao = new MapToTipo06DAOWithControl();
		List<Tipo06EstadoLineaDAO> liDaos6 = mapToTipo06dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos6.size(); i++) {
				//Insercion en BBDD
				liDaos6.get(i).setRESPONSE_ID(responseId);
				liDaos6.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}