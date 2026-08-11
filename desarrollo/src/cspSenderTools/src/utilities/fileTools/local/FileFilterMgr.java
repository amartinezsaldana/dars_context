package utilities.fileTools.local;

import java.io.File;
import java.io.FilenameFilter;

import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTPFileFilter;

public class FileFilterMgr {
	//sobre este filtro haremos el override
	private FilenameFilter fileNameFilter;
	private FTPFileFilter ftpFileFilter;
	
	/**
	 * filtro que bloquea los ficheros que empiezan con alguna de las Strings del array recibido por parametro
	 * 
	 * @param rejectStarts
	 * @return
	 */
	public FilenameFilter fileFilterRejectStartWith(final String [] rejectStarts){
		
		fileNameFilter = new FilenameFilter() {
			
			@Override
			public boolean accept(File dir, String name) {
				for (String string : rejectStarts) {
					if(name.startsWith(string)){
        				return false;
        			}
				}
				
				return true;
			}
		};
		
		return fileNameFilter;
	}
	/**
	 * filtro que bloquea los ficheros que terminan con alguna de las Strings del array recibido por parametro
	 * @param rejectEnds
	 * @return
	 */
	public FilenameFilter fileFilterRejectEndWith(final String [] rejectEnds){
		
		fileNameFilter = new FilenameFilter() {
			
			@Override
			public boolean accept(File dir, String name) {
				for (String string : rejectEnds) {
					if(name.endsWith(string)){
        				return false;
        			}
				}
				
				return true;
			}
		};
		
		return fileNameFilter;
		
	}
	
	/**
	 * filtro que bloquea los ficheros que contienen alguna de las Strings del array recibido por parametro
	 * @param rejectContains
	 * @return
	 */
	public FilenameFilter fileFilterRejectContains(final String [] rejectContains){
		
		fileNameFilter = new FilenameFilter() {
			
			@Override
			public boolean accept(File dir, String name) {
				for (String string : rejectContains) {
					if(name.contains(string)){
        				return false;
        			}
				}
				
				return true;
			}
		};
		
		return fileNameFilter;
		
	}
	
	/**
	 * filtro que bloquea los ficheros que empiezan o terminan con alguna de las Strings de su array correspondiente recibido por parametro recibido por parametro
	 * @param rejectStarts
	 * @param rejectEnds
	 * @return
	 */
	public FilenameFilter fileFilterRejectStartOrEndWith(final String rejectStarts, final String rejectEnds){
		
			fileNameFilter = new FilenameFilter() {
			
				@Override
				public boolean accept(File dir, String name) {
					/*Se comprueba si la propiedad recogida para filtrar es nula o vacía*/
					if(rejectStarts != null && !rejectStarts.isEmpty()){
						String [] rejectStartsArray = rejectStarts.split(",");
						for(String string : rejectStartsArray){
							/*Se itera el bucle buscando coincidencias en la cadena recibida*/
							if(name.startsWith(string)){
		        				return false;
		        			}
						}
					}
					/*Se comprueba si la propiedad recogida para filtrar es nula o vacía*/
					if(rejectEnds != null && !rejectEnds.isEmpty()){
						String [] rejectEndsArray = rejectEnds.split(",");
						for(String string : rejectEndsArray){
							/*Se itera el bucle buscando coincidencias en la cadena recibida*/
							if(name.endsWith(string)){
		        				return false;
		        			}
						}
					}

					return true;
				}
			};

		return fileNameFilter;
		
	}
	
	/**
	 * filtro que bloquea los ficheros que empiezan o terminan con alguna de las Strings de su array correspondiente recibido por parametro recibido por parametro
	 * @param rejectStarts
	 * @param rejectEnds
	 * @return
	 */
	public FTPFileFilter ftpFileFilterRejectStartOrEndWith(final String rejectStarts, final String rejectEnds){
		

			ftpFileFilter = new FTPFileFilter() {
			
				@Override
				public boolean accept(FTPFile file) {
					String name = file.getName();
					/*Se comprueba si la propiedad recogida para filtrar es nula o vacía*/
					if(rejectStarts != null && !rejectStarts.isEmpty()){
						String [] rejectStartsArray = rejectStarts.split(",");
						/*Se itera el bucle buscando coincidencias en la cadena recibida*/
						for(String string : rejectStartsArray){
							if(name.startsWith(string)){
		        				return false;
		        			}
						}
					}
					/*Se comprueba si la propiedad recogida para filtrar es nula o vacía*/
					if(rejectEnds != null && !rejectEnds.isEmpty()){
						String [] rejectEndsArray = rejectEnds.split(",");
						/*Se itera el bucle buscando coincidencias en la cadena recibida*/
						for(String string : rejectEndsArray){
							if(name.endsWith(string)){
		        				return false;
		        			}
						}
					}
					
					return true;
				}
			};

		return ftpFileFilter;
		
	}
}
