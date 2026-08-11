package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo03ContratoDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo03DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI03WithControl {
	public MapToDaoAndInsertETSI03WithControl(File receivedFile, List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId) throws RdhiManagerException{
		MapToTipo03DAOWithControl mapToTipo03dao = new MapToTipo03DAOWithControl();
		List<Tipo03ContratoDAO> liDaos3 = mapToTipo03dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos3.size(); i++) {
				//Insercion en BBDD
				liDaos3.get(i).setRESPONSE_ID(responseId);
				liDaos3.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}