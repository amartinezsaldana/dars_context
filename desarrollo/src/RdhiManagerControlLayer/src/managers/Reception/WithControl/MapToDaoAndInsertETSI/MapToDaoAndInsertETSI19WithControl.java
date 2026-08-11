package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo19TraficoEmailDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo19DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI19WithControl {
	public MapToDaoAndInsertETSI19WithControl(File receivedFile,List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId) throws RdhiManagerException{
		MapToTipo19DAOWithControl mapToTipo19dao = new MapToTipo19DAOWithControl();
		List<Tipo19TraficoEmailDAO> liDaos19 = mapToTipo19dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos19.size(); i++) {
				//Insercion en BBDD
				liDaos19.get(i).setRESPONSE_ID(responseId);
				liDaos19.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
