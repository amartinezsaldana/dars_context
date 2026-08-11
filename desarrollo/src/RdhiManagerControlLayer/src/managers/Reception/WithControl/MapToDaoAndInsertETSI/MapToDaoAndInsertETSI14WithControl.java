package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import generatedClasses.RetainedDataMessage;
import hibernateRspWithControlDaos.Tipo14TraficoAbonadosDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo14DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI14WithControl {
	public MapToDaoAndInsertETSI14WithControl(File receivedFile, List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId,RetainedDataMessage retainedDataMsg) throws RdhiManagerException{
		MapToTipo14DAOWithControl mapToTipo14dao = new MapToTipo14DAOWithControl();
		List<Tipo14TraficoAbonadosDAO> liDaos14 = mapToTipo14dao.mapDAOFromResponse(retainedDataMsg.getRetainedDataHeader(),responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos14.size(); i++) {
				//Insercion en BBDD
				liDaos14.get(i).setRESPONSE_ID(responseId);
				liDaos14.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
