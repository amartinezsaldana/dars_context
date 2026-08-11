package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import generatedClasses.RetainedDataMessage;
import hibernateRspWithControlDaos.Tipo13TraficoBtsDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo13DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI13WithControl {
	public MapToDaoAndInsertETSI13WithControl(File receivedFile, List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId,RetainedDataMessage retainedDataMsg) throws RdhiManagerException{
		MapToTipo13DAOWithControl mapToTipo13dao = new MapToTipo13DAOWithControl();
		List<Tipo13TraficoBtsDAO> liDaos13 = mapToTipo13dao.mapDAOFromResponse(retainedDataMsg.getRetainedDataHeader(),responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos13.size(); i++) {
				//Insercion en BBDD
				liDaos13.get(i).setRESPONSE_ID(responseId);
				liDaos13.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
