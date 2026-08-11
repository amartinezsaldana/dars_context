package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo16TitularInternetDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo16DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI16WithControl {
	public MapToDaoAndInsertETSI16WithControl(File receivedFile,List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId) throws RdhiManagerException{
		MapToTipo16DAOWithControl mapToTipo16dao = new MapToTipo16DAOWithControl();
		List<Tipo16TitularInternetDAO> liDaos16 = mapToTipo16dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos16.size(); i++) {
				//Insercion en BBDD
				liDaos16.get(i).setRESPONSE_ID(responseId);
				liDaos16.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}