package customDAOs;

import utilities.constants.SgiConstants;
import hibernateDAOs.IncidencesDAO;

/**
 * Clase custom para ejecuciones complejas en la BBDD
 * @author DARS
 *
 */
public class CustomIncDAO extends IncidencesDAO{

	public String query;
	/*Variables para almacenar la cadena query formada para cada tipo de incidencia a añadir a la query de carga de datos de la incidencia.*/
	private String selectIncFieldQuery = "";
	private String joinIncFieldQuery = "";

	//Atributo adicional para la generacion de la incidencia
	private String P_INC_REF_NUMBER_STR;
	private String INC_TYPE_SHOW;
	private String STATE_SHOW;

	/*Atributos necesarios para la carga de datos de la incidencia en el formulario.*/
	
	/*Atributo necesario para la comprobacion del editing_user de la incidencia.*/
	private String CHECKED_EDIT_USER_NAME;
	
	/***********************/

	public CustomIncDAO(){
	}

	public String getP_INC_REF_NUMBER_STR() {
		return P_INC_REF_NUMBER_STR;
	}

	/**
	 * Metodo para obtener la cadena del numero de referencia de la incidencia y calcular el valor del secuencial a utilizar
	 * @param incTypeAlias
	 * @param year
	 * @return P_IN_INC_REF_NUMBER_STR
	 */
	public void setP_INC_REF_NUMBER_STR(String incTypeAlias, String year) {
		//Cadena para la comprobacion de los numeros de referencia de incidencias para obtener el siguiente.
		this.P_INC_REF_NUMBER_STR = incTypeAlias+"_%%_"+year;
	}

	public String getINC_TYPE_SHOW() {
		return INC_TYPE_SHOW;
	}

	public void setINC_TYPE_SHOW(String iNC_TYPE_SHOW) {
		INC_TYPE_SHOW = iNC_TYPE_SHOW;
	}

	public String getSTATE_SHOW() {
		return STATE_SHOW;
	}

	public void setSTATE_SHOW(String sTATE_SHOW) {
		STATE_SHOW = sTATE_SHOW;
	}

	public String getCHECKED_EDIT_USER_NAME() {
		return CHECKED_EDIT_USER_NAME;
	}

	public void setCHECKED_EDIT_USER_NAME(String cHECKED_EDIT_USER_NAME) {
		CHECKED_EDIT_USER_NAME = cHECKED_EDIT_USER_NAME;
	}

	/**
	 * Obtenemos la query para realizar la carga de los datos de la incidencia en el grid.
	 * @return
	 */
	public String getQueryLoadIncGrid(int incTypeId) {
		
//		query = " SELECT "+this.getTabla()+".*, INC_TYPES.INC_TYPE_SHOW as INC_TYPE_SHOW, " +
//				" INC_STATES.STATE_SHOW as STATE_SHOW FROM " + this.getTabla() +
//				" JOIN INC_TYPES ON INCIDENCES.INC_TYPE_ID = INC_TYPES.INC_TYPE_PK_ID "+
//				" JOIN INC_STATES ON INCIDENCES.STATE_ID = INC_STATES.STATE_PK_ID ";

		mapQueryFromIncType(incTypeId);
		
		query = "SELECT "+this.getTabla()+".*, INC_TYPES.INC_TYPE_SHOW as INC_TYPE_SHOW " +
				this.selectIncFieldQuery +
				" ,INC_STATES.STATE_SHOW as STATE_SHOW FROM " + this.getTabla() + " "+
				//TEST
				this.joinIncFieldQuery +
				"JOIN INC_TYPES ON INCIDENCES.INC_TYPE_ID = INC_TYPES.INC_TYPE_PK_ID "+
				"JOIN INC_STATES ON INCIDENCES.STATE_ID = INC_STATES.STATE_PK_ID " ;
				//"WHERE ( " + codGrupoFilter + ") ";
				//"WHERE AD_H_NODE_ID = '0' ";
		
		query+=" INNER JOIN AD_USER_HIERARCHY_RELS ON " +
				TABLA+".AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
				" AND AD_USER_HIERARCHY_RELS.USER_ID = :P_USER_ID ";
//		query = "SELECT "+this.getTabla()+".*, INC_TYPES.INC_TYPE_SHOW as INC_TYPE_SHOW, " +
//				"INC_STATES.STATE_SHOW as STATE_SHOW FROM " + this.getTabla() + " "+
//				"JOIN INC_TYPES ON INCIDENCES.INC_TYPE_ID = INC_TYPES.INC_TYPE_PK_ID "+
//				"JOIN INC_STATES ON INCIDENCES.STATE_ID = INC_STATES.STATE_PK_ID WHERE ( " + codGrupoFilter + ") ";

		return query;
	}
	
	/**
	 * Obtenemos la query para cargar el numero de incidencias del grid.
	 * @return
	 */
	public String getQueryCountIncGrid() {

		query = " SELECT COUNT(*) FROM " + this.getTabla() +
				" JOIN INC_TYPES ON INCIDENCES.INC_TYPE_ID = INC_TYPES.INC_TYPE_PK_ID "+
				" JOIN INC_STATES ON INCIDENCES.STATE_ID = INC_STATES.STATE_PK_ID " +
				this.joinIncFieldQuery;
		query+=" INNER JOIN AD_USER_HIERARCHY_RELS ON " +
				TABLA+".AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
				" AND AD_USER_HIERARCHY_RELS.USER_ID = :P_USER_ID ";
		return query;
	}
//	public String getQueryCountIncGrid(String codGrupoFilter) {
//
//		query = "SELECT COUNT(*) FROM " + this.getTabla() + " "+
//				"JOIN INC_TYPES ON INCIDENCES.INC_TYPE_ID = INC_TYPES.INC_TYPE_PK_ID "+
//				"JOIN INC_STATES ON INCIDENCES.STATE_ID = INC_STATES.STATE_PK_ID " +
//				//"WHERE ( " + codGrupoFilter + ") ";
//				"WHERE AD_H_NODE_ID = '0' ";
//
//		return query;
//	}
//	
	/**
	 * Método para obtener la query para liberar el editing user de una incidencia.
	 * @return
	 */
	public String getReleaseEditUserQuery() {
		update = "UPDATE INCIDENCES SET EDITING_USER_CODE = '' WHERE INC_PK_ID = :INC_PK_ID AND EDITING_USER_CODE = :EDITING_USER_CODE";
		return update;
	}
	
	public String getUpdateIncStateQuery(){
		update = "UPDATE INCIDENCES SET STATE_ID = :STATE_ID WHERE INC_PK_ID = :INC_PK_ID";
		return update;
	}

	public String getRejectIncQuery(){
		update = "UPDATE INCIDENCES SET STATE_ID = :STATE_ID, REJECT_DATE = :REJECT_DATE WHERE INC_PK_ID = :INC_PK_ID";
		return update;
	}
	
	public String getCloseIncQuery(){
		update = "UPDATE INCIDENCES SET STATE_ID = :STATE_ID, CLOSE_DATE = :CLOSE_DATE, " +
				" CLOSE_USER_CODE = :CLOSE_USER_CODE, CLOSE_COD_GRUPO = :CLOSE_COD_GRUPO "+
				" WHERE INC_PK_ID = :INC_PK_ID";
		return update;
	}

	/**
	 * Método que mapea los strings de la cadena de la query para recuperar los datos de la incidencia de BBDD.
	 * @param incTypeId
	 */
	private void mapQueryFromIncType(int incTypeId){

		switch (incTypeId) {
		case SgiConstants.INC_TYPE_ILC:
			//String join
			joinIncFieldQuery = " JOIN INC_FIELD_DATA_HI1 ON INCIDENCES.INC_FIEL_DATA_ID = INC_FIELD_DATA_HI1.HI1_IN_FIELD_DATA_PK_ID ";
			//String Select
			selectIncFieldQuery = " ,INC_FIELD_DATA_HI1.HI1_REQUEST_NUMBER as INC_REQ_NUMBER " +
					" ,INC_FIELD_DATA_HI1.CSP_ID as INC_CSP_ID " + 
					" ,INC_FIELD_DATA_HI1.LEA_ID as INC_LEA_ID " +
					" ,INC_FIELD_DATA_HI1.PROCEDURE_TYPE_ID as INC_PROCEDURE_TYPE " +
					" ,INC_FIELD_DATA_HI1.PROCEDURE_NUMBER as INC_PROCEDURE_NUMBER " +
					" ,INC_FIELD_DATA_HI1.COURT_ID as INC_COURT_ID ";
			break;
		case SgiConstants.INC_TYPE_CD:
			//String join
			joinIncFieldQuery = " JOIN INC_FIELD_DATA_CD ON INCIDENCES.INC_FIEL_DATA_ID = INC_FIELD_DATA_CD.CD_IN_FIELD_DATA_PK_ID ";
			//String Select
			selectIncFieldQuery = " ,INC_FIELD_DATA_CD.CD_REQUEST_NUMBER as INC_REQ_NUMBER " +
					" ,INC_FIELD_DATA_CD.CSP_ID as INC_CSP_ID " + 
					" ,INC_FIELD_DATA_CD.LEA_ID as INC_LEA_ID " +
					" ,INC_FIELD_DATA_CD.PROCEDURE_TYPE_ID as INC_PROCEDURE_TYPE " +
					" ,INC_FIELD_DATA_CD.PROCEDURE_NUMBER as INC_PROCEDURE_NUMBER " +
					" ,INC_FIELD_DATA_CD.COURT_ID as INC_COURT_ID ";
			break;
		case SgiConstants.INC_TYPE_HW:
			//TODO añadir el join y los datos de la tabla 'Incidencias de Hardware' cuando se añada al proyecto
			break;
		case SgiConstants.INC_TYPE_SW:
			//TODO añadir el join y los datos de la tabla 'Incidencias de Software' cuando se añada al proyecto
			break;
		case SgiConstants.INC_TYPE_DARS:
			//TODO añadir el join y los datos de la tabla 'Incidencias sobre el sistema de DARS' cuando se añada al proyecto
			break;
		case SgiConstants.INC_TYPE_RET_ILC:
			//TODO añadir el join y los datos de la tabla 'Incidencias de reiteracion ILC' cuando se añada al proyecto
			break;
		case SgiConstants.INC_TYPE_RET_CD:
			//TODO añadir el join y los datos de la tabla 'Incidencias de reiteracion CD' cuando se añada al proyecto
			break;
		case SgiConstants.INC_TYPE_BBR:
			//TODO añadir el join y los datos de la tabla 'Incidencias de BLACKBERRY' cuando se añada al proyecto
			break;
		case SgiConstants.INC_TYPE_OTHER:
			//TODO añadir el join y los datos de la tabla 'Incidencias de OTRAS' cuando se añada al proyecto
			break;
		}
	}

	/**
	 * Método para obtener la query para la carga de todos los datos necesarios de la incidencia.
	 * @return
	 */
	public String getQueryLoadIncData(int incTypeId){

		/*En funcion del tipo de incidencia, completaremos la query de carga de datos con la tabla de la que tenemos 
		 * que hacer join y los datos para hacer el select de los datos.
		 * La cadena de la query a utilizar se almacenará en los atributos: selectFieldQuery y joinFieldQuery respectivamente*/
		this.mapQueryFromIncType(incTypeId);

		query = "SELECT "+this.getTabla()+".*, INCIDENCES.CREATION_DATE as CREATION_HOUR, " +
				"INCIDENCES.REJECT_DATE as INC_REJECT_DATE, " +
				"INCIDENCES.CLOSE_DATE as INC_CLOSE_DATE "+
				this.selectIncFieldQuery +
				"FROM " + this.getTabla() + " "+
				"JOIN INC_TYPES ON INCIDENCES.INC_TYPE_ID = INC_TYPES.INC_TYPE_PK_ID "+
				"JOIN INC_STATES ON INCIDENCES.STATE_ID = INC_STATES.STATE_PK_ID " +
				//"LEFT JOIN INC_COMMENTS ON INC_COMMENTS.INC_ID = INCIDENCES.INC_PK_ID " +
				this.joinIncFieldQuery +
				"WHERE INCIDENCES.INC_PK_ID = :INC_ID ";
		return query;
	}

}
