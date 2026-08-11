package customDAOs;

import hibernateDAOs.IncCommentsDAO;

public class CustomCommentsDAO extends IncCommentsDAO{

	protected String query;
	//Atributos para los datos de los comentarios de la carga del formulario.
	private String GENERIC_COMMENT_DATA;
	private String REJECT_COMMENT_DATA;
	private String CLOSE_COMMENT_DATA;
	
	//Atributos para las fechas de los comentarios de la carga del formulario.
//	private String GENERIC_COMMENT_DATE;
//	private String REJECT_COMMENT_DATE;
//	private String CLOSE_COMMENT_DATE;
	
	public String getGENERIC_COMMENT_DATA() {
		return GENERIC_COMMENT_DATA;
	}
	public void setGENERIC_COMMENT_DATA(String gENERIC_COMMENT_DATA) {
		GENERIC_COMMENT_DATA = gENERIC_COMMENT_DATA;
	}

	public String getREJECT_COMMENT_DATA() {
		return REJECT_COMMENT_DATA;
	}
	public void setREJECT_COMMENT_DATA(String rEJECT_COMMENT_DATA) {
		REJECT_COMMENT_DATA = rEJECT_COMMENT_DATA;
	}
	public String getCLOSE_COMMENT_DATA() {
		return CLOSE_COMMENT_DATA;
	}
	public void setCLOSE_COMMENT_DATA(String cLOSE_COMMENT_DATA) {
		CLOSE_COMMENT_DATA = cLOSE_COMMENT_DATA;
	}
//	public String getGENERIC_COMMENT_DATE() {
//		return GENERIC_COMMENT_DATE;
//	}
//	public void setGENERIC_COMMENT_DATE(String gENERIC_COMMENT_DATE) {
//		GENERIC_COMMENT_DATE = gENERIC_COMMENT_DATE;
//	}
//	public String getREJECT_COMMENT_DATE() {
//		return REJECT_COMMENT_DATE;
//	}
//	public void setREJECT_COMMENT_DATE(String rEJECT_COMMENT_DATE) {
//		REJECT_COMMENT_DATE = rEJECT_COMMENT_DATE;
//	}
//	public String getCLOSE_COMMENT_DATE() {
//		return CLOSE_COMMENT_DATE;
//	}
//	public void setCLOSE_COMMENT_DATE(String cLOSE_COMMENT_DATE) {
//		CLOSE_COMMENT_DATE = cLOSE_COMMENT_DATE;
//	}

	/**
	 * Metodo para recuperar el comentario más reciente de un tipo en concreto para mostrarlos en lso campos 
	 * correspondientes del formulario de la incidencia.
	 * @param mapComment (propiedad del DAO que tendremos que mapear)
	 * @return
	 */
	public String getLastCommentQuery(int commentTypeId){
		
		String mapAttribute = "";
		//String mapDate = "";
		switch(commentTypeId){
		case 1: 
			mapAttribute="GENERIC_COMMENT_DATA";
			//mapDate= "CUST_COMMENT_DATE";
			break;
		case 2:
			mapAttribute="REJECT_COMMENT_DATA";
			//mapDate= "REJECT_COMMENT_DATE";
			break;
		case 3:
			mapAttribute="CLOSE_COMMENT_DATA";
			//mapDate= "CLOSE_COMMENT_DATE";
			break;
		}
		query = "SELECT * FROM  (SELECT INC_ID, COMMENT_DATE, COMMENT_DATA as "+mapAttribute+ " , COM_TYPE_ID "+
				" FROM INC_COMMENTS  WHERE INC_ID = :INC_ID AND COM_TYPE_ID = :COM_TYPE_ID "+
				" ORDER BY COMMENT_DATE DESC ) WHERE ROWNUM = 1";
		
		return query ;
	}
}
