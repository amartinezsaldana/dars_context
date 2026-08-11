package es.dars.sigma.generic.implement;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Vector;

import es.dars.sigma.generic.interfaces.ControlFileInterface;
import es.dars.sigma.generic.managers.RemoteSystemMgr;
import es.dars.sigma.lecrim.managers.LecrimValidationMgr;
import files.FileUtilities;
import files.PathItem;
import hibernateBeans.CspsBean;
import hibernateLecBeans.Fc003DestinatariosBean;
import managers.xml.LecXmlGenerationMgr;
import utilities.Utiles;

public class LecStandardFileImp implements ControlFileInterface {

	public void sendRequestFile(File reqFile, ArrayList<Fc003DestinatariosBean> fc003DestinatariosBeanArray)
			throws Exception {
		RemoteSystemMgr remoteSystemMgr = new RemoteSystemMgr();
		FileUtilities fuDestino = new FileUtilities();

		Vector<File> vFile = new Vector<File>();
		vFile.add(reqFile);

		try {
			for (Fc003DestinatariosBean destBean : fc003DestinatariosBeanArray) {
				PathItem pi = new PathItem();

				/*
				 * Comprobamos si el destinatario es una CSP o un MC y cargamos su nombre en el
				 * PathItem
				 */
				if (destBean.getFC003_CSP_ID() != 0) {
					CspsBean cspbean = remoteSystemMgr.getCspBeanFromId((int) destBean.getFC003_CSP_ID());
					pi.setCsp(cspbean.getCSP_ALIAS());
				} else {
					pi.setMc(remoteSystemMgr.getMcByLeaId((int) destBean.getFC003_MC_ID()));
				}

				/* Obtenemos la fecha actual formateada y la cargamos en el PathItem */
				String fechaDir = Utiles.formatDateToMil(new Date());
				pi.setDate(fechaDir);

				/* Copiamos el fichero a la ruta de destino */
				fuDestino.copyFilesToPathByInfoPathId((int) destBean.getFC003_INFO_PATH_ID(), vFile, pi);
				Utiles.log.infoLog("Fichero " + vFile + "enviado con éxito");
			}
		} catch (Exception e) {
			Utiles.log.infoErrorLog(
					"Error en el envío del fichero " + vFile + " de la petición " + reqFile + " : " + e.getMessage());
			throw e;
		}

	}

	public void signRequestFile(String fileName, String filePath) throws Exception {
		try {
			LecXmlGenerationMgr lecXmlGenMgr = new LecXmlGenerationMgr();
			LecrimValidationMgr lecValidationMgr = new LecrimValidationMgr();

			/* Firmamos el fichero de la peticion recogida */
			lecXmlGenMgr.signXml(filePath, fileName);

			/* Validamos el fichero firmado */
			lecValidationMgr.validateXml(filePath, fileName);
		} catch (Exception e) {
			Utiles.log
					.infoErrorLog("Error en la firma del fichero de la petición " + fileName + " : " + e.getMessage());
			throw e;
		}
	}

	@Override
	public String fileGeneration(int hi1ReqPkId, long cspInfoValue, int infoPathId, long fc002Id, long fc001Id)
			throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

}
