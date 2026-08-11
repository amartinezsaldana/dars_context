package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo08FacturaDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo08DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI08WithControl {
	public MapToDaoAndInsertETSI08WithControl(File receivedFile, List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId) throws RdhiManagerException{
		MapToTipo08DAOWithControl mapToTipo08dao = new MapToTipo08DAOWithControl();
		List<Tipo08FacturaDAO> liDaos8 = mapToTipo08dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos8.size(); i++) {
				//Insercion en BBDD
				liDaos8.get(i).setRESPONSE_ID(responseId);
				liDaos8.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
