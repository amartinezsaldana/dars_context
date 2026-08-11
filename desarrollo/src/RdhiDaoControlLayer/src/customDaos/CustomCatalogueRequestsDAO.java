package customDaos;

import java.util.Vector;

import utilities.FiltroRDHI;
import hibernateDaos.CatalogueRequestsDAO;

public class CustomCatalogueRequestsDAO extends CatalogueRequestsDAO {
	public static final String TABLA = "CATALOGUE_REQUESTS";
	public static final String ALIAS = "catalogue_requests";

	/**
	 * Metodo para obtener la query para consultar si el identificador de la peticion existe en la base de datos
	 * @param requestIdentifier
	 * @return
	 */
	public String getSelectFromRequestIdentifier(String requestIdentifier)
	{
		select = "select * from "+TABLA+" where "+TABLA+".CATALOGUE_REQUEST_SHOW like '%"+requestIdentifier+"%'";
		return select;
	}
	
	/**
	 * Metodo para obtener la query que consulta  las peticiones del catalogo filtradas por los distintos parametros. 
	 * Se separa el filtro para el csp para simplificar la forma de generar la query
	 *  
	 * @param inicio
	 * @param numRegistros
	 * @param sort
	 * @param dir
	 * @param filtros
	 * @param cspId
	 * @return
	 */
	public String getSelectFilterByCspImplementsCR(int inicio, int numRegistros, String sort, String dir, Vector<FiltroRDHI> filtros, int cspId)
	{
		select = "select "+TABLA+".* from "+TABLA+" INNER JOIN (SELECT CR_ID FROM CSP_IMPLEMENTS_CR WHERE CSP_ID = "+cspId+" AND CSP_IMPLEMENTS_CR.CR_IMPLEMENTED = 1) CRCSP ON "+TABLA+".CR_ID = CRCSP.CR_ID";
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+=" where 1=1";
			select+= getFiltro(filtros);
		}

		if(sort!=null )
			select+=" order by "+TABLA+"."+sort+" "+dir;
	
		if(inicio >= 0 && numRegistros > 0)
		{
			//le reemplazamos el "select" por "SELECT ROWNUM as NUM,"
			select = select.replaceFirst("SELECT ", "SELECT ROWNUM as NUM, ");
			select = "SELECT * FROM ("+select+") WHERE NUM BETWEEN "+inicio+" AND "+ numRegistros;
		}
		
		log.infoLog("getSelectFilterByCspImplementsCR(): "+select);
		return select;
	}
}
