package es.dars.sigma.lecrim.interfaces.implement;

import java.io.File;

import es.dars.sigma.generic.interfaces.ReceptionInterface;
import exceptions.HistoricalException;
import exceptions.RdhiDAOException;
import utilities.Utiles;

public class LecReceptionOmvImpl implements ReceptionInterface {

	// TODO QUEDARA PENDIENTE LA IMPLEMENTACION DEL PROCESADO DE FICHEROS DE
	// OPERADORAS VIRTUALES.
	@Override
	public void processReceivedFile(File receivedFile) throws RdhiDAOException, HistoricalException, Exception {
	}

	@Override
	public boolean validateReceivedFile(File receivedFile) throws RdhiDAOException, HistoricalException, Exception {
		boolean validationOk = false;
		try {

		} catch (Exception e) {
			Utiles.log.infoErrorLog(
					"Error en clase " + this.getClass() + " en el método validateReceivedFile :" + e.getMessage());

		}
		return validationOk;
	}

}
