package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo24FechaActServicioDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo24DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI24WithControl {
	public MapToDaoAndInsertETSI24WithControl(File receivedFile, List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId) throws RdhiManagerException{
		MapToTipo24DAOWithControl mapToTipo24dao = new MapToTipo24DAOWithControl();
		List<Tipo24FechaActServicioDAO> liDaos24 = mapToTipo24dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos24.size(); i++) {
				//Insercion en BBDD
				liDaos24.get(i).setRESPONSE_ID(responseId);
				liDaos24.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
