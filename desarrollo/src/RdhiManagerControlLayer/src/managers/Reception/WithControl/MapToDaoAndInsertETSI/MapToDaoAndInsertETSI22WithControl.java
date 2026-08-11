package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo22TitularEmailDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo22DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI22WithControl {
	public MapToDaoAndInsertETSI22WithControl(File receivedFile,List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId) throws RdhiManagerException{
		MapToTipo22DAOWithControl mapToTipo22dao = new MapToTipo22DAOWithControl();
		List<Tipo22TitularEmailDAO> liDaos22 = mapToTipo22dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos22.size(); i++) {
				//Insercion en BBDD
				liDaos22.get(i).setRESPONSE_ID(responseId);
				liDaos22.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
