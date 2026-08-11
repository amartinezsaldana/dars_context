package managers;

import hibernateRspWithControlDaos.SignaturesDAO;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Date;

import utilities.Utiles;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import exceptions.RdhiNoPropertyFoundException;
import files.FileUtilities;

public class SignMgr extends AbstractMgr{
	
	public int insertSignature(String fileName, String filePath, int signatureTypeId, int responseId) throws RdhiManagerException {
		try {
			
			SignaturesDAO signaturesDAO = new SignaturesDAO();
			
			signaturesDAO.setSIGNATURE_PATH(filePath);
			signaturesDAO.setSIGNATURE_FILENAME(fileName);
			signaturesDAO.setSIGNATURE_TYPE_ID(signatureTypeId);
			signaturesDAO.setSIGNATURE_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
			signaturesDAO.setSIGNATURE_ID(0);
			signaturesDAO.setRESPONSE_ID(responseId);

			return signaturesDAO.insert(null, 0);
		}catch (RdhiDAOException e){
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
				throw new RdhiManagerException(e.getMessage());
		}catch (Exception e) {
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
				throw new RdhiManagerException(e.getMessage());
		}
	}
	/**
	 * Funcion para obtener el nombre de el fichero de firma correspondiente al pasado como argumento
	 * @param omvFile
	 * @return
	 */
	public static File getSignFile(File omvFile){
		File signFile = null;
		

		try {
			String filePath = omvFile.getParent();
			String fileName = omvFile.getName();
			
			signFile = new File(filePath+"/"+fileName+Utiles.readConfigWithException("signFileExtension","DwmsConfig"));
			
			if(!signFile.exists()){
				signFile = null;
			}
		} catch (FileNotFoundException e) {
			Utiles.log.infoLog("El archivo "+omvFile.getAbsolutePath()+" no tiene firma asociada");
		} catch (IOException e) {
			Utiles.log.infoLog("El archivo "+omvFile.getAbsolutePath()+" no tiene firma asociada");
		} catch (URISyntaxException e) {
			Utiles.log.infoLog("El archivo "+omvFile.getAbsolutePath()+" no tiene firma asociada");
		} catch (RdhiNoPropertyFoundException e) {
			Utiles.log.infoLog("El archivo "+omvFile.getAbsolutePath()+" no tiene firma asociada");
		} catch (Exception e) {
			Utiles.log.infoLog("El archivo "+omvFile.getAbsolutePath()+" no tiene firma asociada");
		}
		return signFile;
		
	}
	
	/**
	 * función para obtener el nombre del fichero de firma renombrado.
	 * @param fu
	 * @param file
	 * @param date
	 * @return
	 * @throws RdhiException
	 * @throws IOException
	 * @throws RdhiDAOException
	 */
	public static File renameOmvSignFileWithCurrentDate(FileUtilities fu, File file,Date date) throws RdhiException, IOException{
		//Fecha en la que recibimos el fichero.

		String fechaFile = Utiles.formatDateToSec(date);

		/*Cargamos la ruta del fichero recibido*/         	

		String fileNameNoDate = file.getName();
		String[] reqNumberStr = fileNameNoDate.split("\\.");
		String fileNameDate=reqNumberStr[0]+"_"+fechaFile;
		
		for (int i = 1; i < reqNumberStr.length; i++) {
			fileNameDate+="."+reqNumberStr[i];
		}

		fu.renameFileAfterLoad(fileNameNoDate, fileNameDate);
		File signFileAfterRename = new File(fu.getPathAfterLoad()+fileNameDate);
		return signFileAfterRename;
	}
	

}
