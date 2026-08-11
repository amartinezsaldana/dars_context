package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import generatedClasses.RetainedDataMessage;
import hibernateRspWithControlDaos.Tipo12TrafDatosYLocDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo12DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI12WithControl {
	public MapToDaoAndInsertETSI12WithControl(File receivedFile,List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId,RetainedDataMessage retainedDataMsg) throws RdhiManagerException{
		MapToTipo12DAOWithControl mapToTipo12dao = new MapToTipo12DAOWithControl();
		List<Tipo12TrafDatosYLocDAO> liDaos12 = mapToTipo12dao.mapDAOFromResponse(retainedDataMsg.getRetainedDataHeader(),responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos12.size(); i++) {
				//Insercion en BBDD
				liDaos12.get(i).setRESPONSE_ID(responseId);
				liDaos12.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
