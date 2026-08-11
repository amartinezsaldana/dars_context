package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import generatedClasses.RetainedDataMessage;
import hibernateRspWithControlDaos.Tipo09TraficoDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo09DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI09WithControl {
	public MapToDaoAndInsertETSI09WithControl(File receivedFile, List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId,RetainedDataMessage retainedDataMsg) throws RdhiManagerException{
		MapToTipo09DAOWithControl mapToTipo09dao = new MapToTipo09DAOWithControl();
		List<Tipo09TraficoDAO> liDaos9 = mapToTipo09dao.mapDAOFromResponse(retainedDataMsg.getRetainedDataHeader(),responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos9.size(); i++) {
				//Insercion en BBDD
				liDaos9.get(i).setRESPONSE_ID(responseId);
				liDaos9.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
