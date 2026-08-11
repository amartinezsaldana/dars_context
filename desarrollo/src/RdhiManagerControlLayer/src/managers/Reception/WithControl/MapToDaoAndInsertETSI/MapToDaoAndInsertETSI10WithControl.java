package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import generatedClasses.RetainedDataMessage;
import hibernateRspWithControlDaos.Tipo10TraficoYLocDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo10DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI10WithControl {
	public MapToDaoAndInsertETSI10WithControl(File receivedFile, List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId,RetainedDataMessage retainedDataMsg) throws RdhiManagerException{
		MapToTipo10DAOWithControl mapToTipo10dao = new MapToTipo10DAOWithControl();
		List<Tipo10TraficoYLocDAO> liDaos10 = mapToTipo10dao.mapDAOFromResponse(retainedDataMsg.getRetainedDataHeader(),responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos10.size(); i++) {
				//Insercion en BBDD
				liDaos10.get(i).setRESPONSE_ID(responseId);
				liDaos10.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
