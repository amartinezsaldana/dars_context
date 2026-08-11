package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo17InfoIpYPuertosDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo17DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI17WithControl {
	public MapToDaoAndInsertETSI17WithControl(File receivedFile,List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId) throws RdhiManagerException{
		MapToTipo17DAOWithControl mapToTipo17dao = new MapToTipo17DAOWithControl();
		List<Tipo17InfoIpYPuertosDAO> liDaos17 = mapToTipo17dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos17.size(); i++) {
				//Insercion en BBDD
				liDaos17.get(i).setRESPONSE_ID(responseId);
				liDaos17.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
