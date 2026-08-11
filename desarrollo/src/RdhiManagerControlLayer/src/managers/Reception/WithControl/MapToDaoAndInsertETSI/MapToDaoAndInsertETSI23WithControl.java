package managers.Reception.WithControl.MapToDaoAndInsertETSI;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.ResponseRecord;
import hibernateRspWithControlDaos.Tipo23EstadoServicioDAO;

import java.io.File;
import java.util.List;

import managers.Reception.WithControl.ResponseToBean.MapToTipo23DAOWithControl;
import utilities.Utiles;

public class MapToDaoAndInsertETSI23WithControl {
	public MapToDaoAndInsertETSI23WithControl(File receivedFile,List<ResponseRecord> responseRecordList, int ctrlSequenceId, int responseId) throws RdhiManagerException{
		MapToTipo23DAOWithControl mapToTipo23dao = new MapToTipo23DAOWithControl();
		List<Tipo23EstadoServicioDAO> liDaos23 = mapToTipo23dao.mapDAOFromResponse(responseRecordList);
		try {
			Utiles.log.infoLog("Inicio de la inserción de la lista de objetos");
			for(int i = 0 ; i < liDaos23.size(); i++) {
				//Insercion en BBDD
				liDaos23.get(i).setRESPONSE_ID(responseId);
				liDaos23.get(i).insert(null, 0);
				ctrlSequenceId++;
			}
		}catch(RdhiDAOException daoException) {
    		throw new RdhiManagerException(daoException.getMessage());
		}
	}
}
