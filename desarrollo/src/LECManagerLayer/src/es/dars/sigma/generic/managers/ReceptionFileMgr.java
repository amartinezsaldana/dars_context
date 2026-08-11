package es.dars.sigma.generic.managers;

import java.io.File;

import es.dars.sigma.generic.factories.ReceptionFactory;
import es.dars.sigma.generic.interfaces.ReceptionInterface;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class ReceptionFileMgr extends AbstractMgr {

	public static void FileRecieved(File inboxFile, String interfaceType) throws Exception {

		try {
			ReceptionFactory recepFactory = new ReceptionFactory();
			ReceptionInterface recepMgr = recepFactory.getMgr(interfaceType);

			boolean valid = recepMgr.validateReceivedFile(inboxFile);

			if (valid) {
				recepMgr.processReceivedFile(inboxFile);
			}

		} catch (Exception e) {
			Utiles.log.infoErrorLog("Error en la recepción del fichero " + inboxFile + " : " + e.getMessage());
			throw (e);
		}
	}
}
