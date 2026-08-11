package customDaos;

import hibernateDaos.HistoricalFlowStateDAO;

public class CustomHistoricalFlowStateDAO extends HistoricalFlowStateDAO{
	
	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelectByHiRequestId() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".HI_REQUEST_ID='"
				+ this.getHI_REQUEST_ID() + "' AND "+ ALIAS + ".MODULE_ID='" + this.getMODULE_ID() + "'";
		return select;
	}
	public String getUpdatePathByHiRequestId(int hi_request_id,int moduleId,String filePath,String fileName){
		
		String query = "UPDATE HISTORICAL_FLOW_STATE SET" +
				" FILE_PATH = '" + filePath+"', FILE_NAME = '"+fileName +"'"+
			" WHERE HI_REQUEST_ID = "+hi_request_id + " AND "+ ALIAS + ".MODULE_ID=" + moduleId + "";
		
		log.infoLog("getUpdatePathByHiRequestId(): "+query);
		return query;
	}
}