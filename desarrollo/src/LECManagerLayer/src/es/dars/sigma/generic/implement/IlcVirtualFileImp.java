package es.dars.sigma.generic.implement;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Vector;

import org.apache.commons.io.FilenameUtils;

import es.dars.sigma.generic.interfaces.ControlFileInterface;
import es.dars.sigma.generic.managers.RemoteSystemMgr;
import files.FileUtilities;
import files.PathItem;
import hibernateBeans.CspsBean;
import hibernateLecBeans.Fc003DestinatariosBean;
import managers.hi1.Hi1PdfGenerationMgr;
import managers.hi1.Hi1XmlRequestMgr;
import utilities.Utiles;

public class IlcVirtualFileImp implements ControlFileInterface {

	public void sendRequestFile(File reqFile, ArrayList<Fc003DestinatariosBean> fc003DestinatariosBeanArray)
			throws Exception {

		Hi1PdfGenerationMgr hi1PdfGenMgr = new Hi1PdfGenerationMgr();
		RemoteSystemMgr remoteSystemMgr = new RemoteSystemMgr();
		FileUtilities fuDestino = new FileUtilities();
		HashMap<String, byte[]> hMapFiles = new HashMap<String, byte[]>();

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

				// String nameWithoutExt = FilenameUtils.removeExtension(reqFile.getName());
				hMapFiles = hi1PdfGenMgr.generateApiOmvZipFile(reqFile);

				/* Copiamos el fichero a la ruta de destino */
				fuDestino.writeFilesToPathByInfoPathId((int) destBean.getFC003_INFO_PATH_ID(), hMapFiles, pi);
			}
		} catch (Exception e) {
			Utiles.log.infoErrorLog("Error en el envío del fichero de la petición " + reqFile + " : " + e.getMessage());
			throw e;
		}
	}

	public void signRequestFile(String fileName, String filePath) throws Exception {
		/*
		 * Esta implementacion se encuentra vacia puesto que los ficheros con extension
		 * PDF no se firman
		 */
	}

	public String fileGeneration(int hi1ReqPkId, long cspInfoValue, int infoPathId, long fc002Id, long fc001Id)
			throws Exception {

		Hi1PdfGenerationMgr hi1PdfGenMgr = new Hi1PdfGenerationMgr();
		String fileName = "";

		try {
			fileName = hi1PdfGenMgr.generatePdfApiRequestFile(hi1ReqPkId, cspInfoValue, infoPathId, fc002Id, fc001Id);
			Utiles.log.infoLog("Fichero PDF " + fileName + " generado con éxito");

			return fileName;
		} catch (Exception e) {
			Utiles.log.infoErrorLog("Error en la generación del fichero " + fileName + " : " + e.getMessage());
			throw e;
		}
	}

}
