package managers;

import hibernateDaos.FilesWithAckDAO;

import java.util.Vector;

import exceptions.RdhiManagerException;
import utilities.FiltroRDHI;
import utilities.Log4jGenerator;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class FilesWithAckMgr extends AbstractMgr{
	public static Log4jGenerator log = new Log4jGenerator();

	/**
	 * Metodo que inserta en la BBDD el nombre del fichero que hemos enviado un ACK.
	 * Con esto logramos no enviar el ACK de un fichero mas de una vez.
	 * @param fileName
	 * @return
	 * @throws RdhiManagerException
	 */
	public int insertFileACK(String fileName) throws RdhiManagerException {
		
		int insertACK = -1;
		log.infoLog("Insertamos en la tabla FILE_WITH_ACK un nuevo nombre de fichero.");

		try 
		{
			FilesWithAckDAO customFileACK = new FilesWithAckDAO();
			customFileACK.setFILENAME(fileName);
			insertACK =  customFileACK.insert(null, 0);
		    return insertACK;
		} 
		catch (Exception e) 
		{			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	/**
	 * Metodo que busca el nombre de un fichero en la tabla FILE_WITH_ACK.
	 * @param fileName
	 * @return
	 * @throws RdhiManagerException
	 */
	public int fileACKExists(String nombre) throws RdhiManagerException {
		
		log.infoLog("Buscamos en la tabla FILE_WITH_ACK el nombre del fichero.");
		int count = 0;
		try 
		{
			FilesWithAckDAO customFileACK = new FilesWithAckDAO();
			FiltroRDHI filtroFileName = new FiltroRDHI("FILENAME", nombre, FiltroRDHI.STRING, FiltroRDHI.IGUAL);
			Vector<FiltroRDHI> vectorFiltros = new Vector<FiltroRDHI>();
			vectorFiltros.add(filtroFileName);
			count = customFileACK.getNumRegistros(0, vectorFiltros);
		} 
		catch (Exception e) 
		{			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return count;
	}
}
