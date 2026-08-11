package files.semaphores;

import java.io.IOException;

import exceptions.IoFileAlreadyExistsException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import files.FileUtilities;

public class SemaphoreFileUtilities {

	/***************************************/
	/***************Variables***************/
	/***************************************/
	private FileUtilities fu = null;
	
	/***************************************/
	/**************Constructor**************/
	/***************************************/
	/**
	 * 
	 * @param cPathType
	 * @throws RdhiDAOException 
	 */
	public SemaphoreFileUtilities(int cPathType) throws RdhiDAOException{
		fu = new FileUtilities();
		fu.loadPathByPathType(cPathType, null);
	}
	
	/***************************************/
	/***********Metodos privados************/
	/***************************************/
	
	/***************************************/
	/***********Metodos públicos************/
	/***************************************/
	/**
	 * 
	 * @param fileName
	 * @return
	 * @throws RdhiException
	 * @throws IOException 
	 */
	public boolean tryLock(String fileName) throws RdhiException, IOException{
		try{
			fu.createEmptyFileAfterLoad(fileName);
			return true;
		}catch(IoFileAlreadyExistsException e){
			return false;
		}
	}
	/**
	 * 
	 * @param filename
	 * @throws RdhiException 
	 * @throws IOException 
	 */
	public void unlock(String fileName) throws IOException, RdhiException{
		fu.deleteFileAfterLoad(fileName);
	}

	
	/*Fixme Version 2.1.6 - Rev*/
	/**
	 * Método para comprobar si el FileUtilities esta cargado
	 * @return
	 * @throws RdhiDAOException
	 */
	public boolean isLoaded() throws RdhiDAOException{
		if(fu == null){
			return false;
		}else{
			return fu.isLoaded();
			
		}		
	}
	/*Fixme Version 2.1.6 - Rev*/
	
}
