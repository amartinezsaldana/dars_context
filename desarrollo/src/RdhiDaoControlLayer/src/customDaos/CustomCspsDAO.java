package customDaos;

import hibernateDaos.CspsDAO;

import java.util.Vector;

public class CustomCspsDAO extends CspsDAO {
	
	public static final String TABLA = "CSPS";
	public static final String ALIAS = "csps";
	
	public CustomCspsDAO() {
	}
	
	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase agrupado por CSP_SHOW (de esta forma evitamos csps duplicados)
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelectFiltros(int inicio, int numRegistros, Vector filtros, String orderby, String dir) {
		select = "select MIN(CSP_ID) as CSP_ID, CSP_DESC, CSP_SHOW, MIN(CSP_ALIAS) as CSP_ALIAS from CSPS";
		
		int fin = inicio+numRegistros;

		if(inicio >= 0 && numRegistros > 0)
		{
			//le reemplazamos el "select" por "SELECT ROWNUM as NUM,"
			select = select.replaceFirst("SELECT ", "SELECT ROWNUM as NUM, ");
			select = "SELECT * FROM ("+select+") WHERE NUM BETWEEN "+inicio+" AND "+ fin;
		}
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+=" where 1=1";
			select+= getFiltro(filtros);
		}
			
		select = select.concat(" group by CSP_DESC, CSP_SHOW");
		
		if(orderby!=null )
			select+=" order by "+orderby+" "+dir;
		
		return select;
	}
	
	/**
	 * Método que devuelve la query necesaria para obtener un objeto de esta clase a partir del CSP_ALIAS
	 * 
	 * @param alias
	 * @return
	 */
	public String getSelectFromAlias(String alias)
	{
		//select = "select * from "+TABLA+" where CSP_ALIAS='"+alias+"'";
		select = "Select * from " + TABLA + " " + ALIAS + " where " + ALIAS + ".CSP_ALIAS='" + alias + "'";
		return select;
	}
	
	/**
	 * Método que devuelve la query necesaria para obtener un objeto de esta clase a partir del CSP_ID
	 * 
	 * @param cspId
	 * @return
	 */
	public String getSelectFromCspId(int cspId)
	{
		select = "Select * from " + TABLA + " " + ALIAS + " where " + ALIAS + ".CSP_ID=" + cspId;
		return select;
	}
	
	/**
	 * Método para recuperar los datos de los csps con paginación.
	 * @param inicio
	 * @param numRegistros
	 * @param filtros
	 * @param orderby
	 * @param dir
	 * @return
	 */
	public String getSelectCsps(int inicio, int numRegistros, Vector filtros, String orderby, String dir) {
		
		select = getQueryGetBeans();
		int fin = inicio+numRegistros;

		if(!getQueryGetBeans().toLowerCase().contains("where")){
			select+=" where 1=1";
		}
		if(filtros!=null && !filtros.isEmpty()){
			select+= getFiltro(filtros);
		}

		if(orderby!=null ){
			select+=" order by "+orderby+" "+dir;
		}	
		if(inicio >= 0 && numRegistros > 0)
		{
			/*Reemplazamos el select para añadir el paginado por orden alfabetico*/
			select = "SELECT * FROM (SELECT ROWNUM AS NUM, csps.*  FROM ("+select+") csps ) "+" WHERE NUM > "+inicio+" AND NUM <="+ fin;
		}
		
		return select;
	}
	
	/**
	 * Metodo que devuelve la query para recuperar el número de CSPs para la paginación del combo.
	 * @param filtros
	 * @return
	 */
	public String getSelectCount(Vector filtros){
		select = "SELECT count(*) FROM CSPS csps "; 
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+=" where 1=1";
			select+= getFiltro(filtros);
		}
		select += " order by CSP_SHOW asc"; 
		return select;
	}	
	
}
