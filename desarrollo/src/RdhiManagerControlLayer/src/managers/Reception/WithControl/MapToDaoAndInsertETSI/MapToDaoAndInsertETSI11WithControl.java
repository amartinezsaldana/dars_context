package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import generatedClasses.RetainedDataMessage;
import hibernateRspWithControlDaos.Tipo11TraficoDatosDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo11DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI11WithControl {
	public MapToDaoAndInsertETSI11WithControl(File receivedFile,List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId,RetainedDataMessage retainedDataMsg) throws RdhiManagerException{
		MapToTipo11DAOWithControl mapToTipo11dao = new MapToTipo11DAOWithControl();
		List<Tipo11TraficoDatosDAO> liDaos11 = mapToTipo11dao.mapDAOFromResponse(retainedDataMsg.getRetainedDataHeader(),responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos11.size(); i++) {
				//Insercion en BBDD
				liDaos11.get(i).setRESPONSE_ID(responseId);
				liDaos11.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
