package customDaos;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import customBeans.CustomGruposLeasBean;
import dao.AbstractRdhiDAO;
import exceptions.RdhiDAOException;

public class CustomGruposLeasDAO extends AbstractRdhiDAO {

	private int GRUPO_ID;
	private String COD_GRUPO;
	private int SUPERGRUPO_ID;
	private int LEA_ID;
	private String LEA_DESC;
	private String LEA_SHOW;
	private String LEA_ALIAS;
	private int MODULE_ID;
	
	public int getGRUPO_ID() {
		return GRUPO_ID;
	}

	public void setGRUPO_ID(int gRUPO_ID) {
		GRUPO_ID = gRUPO_ID;
	}

	public String getCOD_GRUPO() {
		return COD_GRUPO;
	}

	public void setCOD_GRUPO(String cOD_GRUPO) {
		COD_GRUPO = cOD_GRUPO;
	}

	public int getSUPERGRUPO_ID() {
		return SUPERGRUPO_ID;
	}

	public void setSUPERGRUPO_ID(int sUPERGRUPO_ID) {
		SUPERGRUPO_ID = sUPERGRUPO_ID;
	}

	public int getLEA_ID() {
		return LEA_ID;
	}

	public void setLEA_ID(int lEA_ID) {
		LEA_ID = lEA_ID;
	}

	public String getLEA_DESC() {
		return LEA_DESC;
	}

	public void setLEA_DESC(String lEA_DESC) {
		LEA_DESC = lEA_DESC;
	}

	public String getLEA_SHOW() {
		return LEA_SHOW;
	}

	public void setLEA_SHOW(String lEA_SHOW) {
		LEA_SHOW = lEA_SHOW;
	}

	public String getLEA_ALIAS() {
		return LEA_ALIAS;
	}

	public void setLEA_ALIAS(String lEA_ALIAS) {
		LEA_ALIAS = lEA_ALIAS;
	}

	public int getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(int mODULE_ID) {
		MODULE_ID = mODULE_ID;
	}
	
	
	public void load(ResultSet r) throws RdhiDAOException {
		try {
			GRUPO_ID =  r.getInt("GRUPO_ID");
			COD_GRUPO = r.getString("COD_GRUPO");
			SUPERGRUPO_ID =  r.getInt("SUPERGRUPO_ID");
			LEA_ID =  r.getInt("LEA_ID");
			LEA_DESC = r.getString("LEA_DESC");
			LEA_SHOW = r.getString("LEA_SHOW");
			LEA_ALIAS = r.getString("LEA_ALIAS");
			MODULE_ID = r.getInt("MODULE_ID");
			
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}
	}
	/**
	 * Metodo que devuelve la query para cargar los supergrupos de los usuarios tipo administrador del arbol GRUPOS-LEA.
	 * @param superGrupoId
	 * @return
	 */
//	public String getSelectForAdminSuperGrupo(Vector<FiltroRDHI> filtros)
//	{
//		select = "select "+SupergruposDAO.ALIAS+".*, count(GRUPOS.GRUPO_ID) AS hasChilds from "+SupergruposDAO.TABLA+" "+SupergruposDAO.ALIAS
//				+" left join GRUPOS ON "+SupergruposDAO.ALIAS+".SUPERGRUPO_ID = GRUPOS.SUPERGRUPO_ID "
//				+" left join LEAS ON GRUPOS.LEA_ID = LEAS.LEA_ID ";
//		
//		if(filtros!=null && !filtros.isEmpty())
//		{
//			select+=" where 1=1";
//			select+= getFiltro(filtros);
//		}
//		select += " group by "+SupergruposDAO.ALIAS+".SUPERGRUPO_ID, "+SupergruposDAO.ALIAS+".SUPERGRUPO_NOMBRE, "+SupergruposDAO.ALIAS+".SUPERGRUPO_DESC, " 
//		+ SupergruposDAO.ALIAS+".ESPECIALIDAD_ID " +" ORDER BY "+SupergruposDAO.ALIAS+".SUPERGRUPO_ID ASC";	
//		return select;
//	}
	
	/**
	 * Metodo que devuelve la query para cargar los supergrupos con LEAS
	 * @return
	 */
//	public String getSelectSuperGrupos(Vector<FiltroRDHI> filtros)
//	{
//		select = "select "+SupergruposDAO.ALIAS+".*, count(GRUPOS.GRUPO_ID) AS hasChilds from "+SupergruposDAO.TABLA+" "+SupergruposDAO.ALIAS
//				+" left join GRUPOS ON "+SupergruposDAO.ALIAS+".SUPERGRUPO_ID = GRUPOS.SUPERGRUPO_ID "
//				+" left join LEAS ON GRUPOS.LEA_ID = LEAS.LEA_ID ";
//		
//		if(filtros!=null && !filtros.isEmpty())
//		{
//			select+=" where 1=1";
//			select+= getFiltro(filtros);
//		}
//
//		select += " group by "+SupergruposDAO.ALIAS+".SUPERGRUPO_ID, "+SupergruposDAO.ALIAS+".SUPERGRUPO_NOMBRE, "+SupergruposDAO.ALIAS+".SUPERGRUPO_DESC, " +
//				" " + SupergruposDAO.ALIAS+".ESPECIALIDAD_ID " +" ORDER BY "+SupergruposDAO.ALIAS+".SUPERGRUPO_ID ASC";
//		return select;
//	}
	
	/**
	 * Metodo que devuelve la query necesaria para cargar los grupos de un superGrupo y los datos del LEA asociados a cada uno de ellos
	 * @param superGrupoId
	 * @return
	 */
//	public String getSelectGruposLEAFromSuperGrupo(Vector<FiltroRDHI> filtros)
//	{
//		select = "select GRUPOS.*, LEAS.LEA_ALIAS, LEAS.LEA_DESC, LEAS.MODULE_ID, LEAS.LEA_SHOW from "+GruposDAO.TABLA +
//				" LEFT JOIN LEAS ON GRUPOS.LEA_ID = LEAS.LEA_ID";
//		
//		if(filtros!=null && !filtros.isEmpty())
//		{
//			select+=" where 1=1";
//			select+= getFiltro(filtros);
//		}
//						
//		return select;
//		
//	}

	public String getQueryUpdateGroupLea(int leaId, String codGrupos){
		String lista = formatListToSql(codGrupos);
		//Deberiamos modificarlo
		//String update = "UPDATE GRUPOS SET LEA_ID = "+leaId+" WHERE ( " + CustomUserGroupDAO.userGroupsQueryBuilder(lista,"GRUPOS") +" )"; 
		String update = "UPDATE GRUPOS SET LEA_ID = "+leaId+" WHERE COD_GRUPO IN ( "+lista+" )";

		return update;
	}
	
	/**
	 * Método para formatear la cadena pasada como parámetro obtenida de un jsonArray
	 * a una cadena sql para clausula 'IN'.
	 * @param codGrupos
	 * @return
	 */
	private String formatListToSql(String codGrupos){
		String lista = codGrupos.replace("[", "");
		lista = lista.replace("]", "");
		lista = lista.replace("\"", "'");
		
		return lista;
	}
	
	@Override
	public String getUpdate() {
		return null;
	}

	@Override
	public String getInsert() {
		return null;
	}

	@Override
	public String getSelect() {
		return null;
	}

	@Override
	public String getDelete() {
		return null;
	}

	@Override
	public String getTabla() {
		return null;
	}

	@Override
	public String getAlias() {
		return null;
	}
	
	@Override
	public Object toBean() throws RdhiDAOException {

		try {
			CustomGruposLeasBean obj = new CustomGruposLeasBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

	
}
