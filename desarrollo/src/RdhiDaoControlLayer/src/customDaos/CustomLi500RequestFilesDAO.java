package customDaos;

import hibernateDaos.Li500RequestFilesDAO;

public class CustomLi500RequestFilesDAO extends Li500RequestFilesDAO{
	

	/**
	 * Metodo que devuelve la query para obtener todos los ficheros generados a partir del pkId y el processId de una peticion de HI1
	 * 
	 * @return
	 */
	public String getSelectHi1RequestFilesByHi1ReqPkIdAndCo001ProcessId() {
		select = "SELECT * FROM "+TABLA+" WHERE LI500_HI1_REQUEST_PK_ID = :P_LI500_HI1_REQUEST_PK_ID AND LI500_CO001_ID = :P_LI500_CO001_ID";
		return select;
	}
	
	
	/**
	 * Metodo que devuelve la query para obtener los datos de un fichero de HI1
	 * 
	 * @return
	 */
	public String getSelectHi1RequestFilesByFileName() {
		select = "SELECT * FROM "+TABLA+" WHERE LI500_FILE_NAME = :P_LI500_FILE_NAME";
		return select;
	}
	
	/**
	 * Metodo que devuelve la query para obtener todos los ficheros relacionados con una peticion de HI1 a partir de su pkId
	 * 
	 * @return
	 */
	public String getSelectHi1RequestFilesByHi1ReqPkId() {
		select = "SELECT * FROM "+TABLA+" WHERE LI500_HI1_REQUEST_PK_ID = :P_LI500_HI1_REQUEST_PK_ID";
		return select;
	}
	
	
	/**
	 * Metodo que devuelve la query para actualizar el CO001_ID de los ficheros relacionados con una peticion de HI1 a partir de la clave compuesta de la tabla
	 * 
	 * @return
	 */
	public String getUpdateCo001IdByHi1ReqPkIdAndFc002Id() {
		update = "UPDATE "+TABLA+" SET LI500_CO001_ID = :P_LI500_CO001_ID WHERE LI500_HI1_REQUEST_PK_ID = :P_LI500_HI1_REQUEST_PK_ID AND LI500_FC002_ID = :P_LI500_FC002_ID";
		return update;
	}

	
	/**
	 * Metodo que devuelve la query para eliminar ficheros relacionados con una peticion de HI1 a partir de su pkId
	 * 
	 * @return
	 */
	public String getDeleteHi1RequestFilesByHi1ReqPkId() {
		delete = "DELETE FROM "+TABLA+" WHERE LI500_HI1_REQUEST_PK_ID = :P_LI500_HI1_REQUEST_PK_ID";
		return delete;
	}
	
	
	/**
	 *  Metodo que devuelve la query para actualizar el FILE_PATH de los ficheros relacionados con una peticion de HI1 a partir de la clave compuesta de la tabla
	 * 
	 * @return
	 */
	public String getUpdateFilePathByHi1ReqPkIdAndFc002Id() {
		update = "UPDATE "+TABLA+" SET LI500_FILE_PATH = :P_LI500_FILE_PATH WHERE LI500_HI1_REQUEST_PK_ID = :P_LI500_HI1_REQUEST_PK_ID AND LI500_FC002_ID = :P_LI500_FC002_ID";
		return update;
	}
}
