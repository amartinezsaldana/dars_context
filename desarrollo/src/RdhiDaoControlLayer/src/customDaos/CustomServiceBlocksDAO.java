package customDaos;

import java.util.Vector;

import utilities.FiltroRDHI;
import hibernateDaos.ServiceBlocksDAO;

public class CustomServiceBlocksDAO extends ServiceBlocksDAO {
	public static final String TABLA = "SERVICE_BLOCKS";
	public static final String ALIAS = "service_blocks";
	
	/**
	 * Metodo que devuelve el select que filtrara los servicios por CSP. Mostrara solo los servicios para los que el CSP seleccionado implemente peticiones.
	 * Se filtraran los servicios tambien por los valores que tengan inputFieldTypesId y requestRspDataTypeId, si tienen un valor valido
	 * 
	 * @param inicio
	 * @param numRegistros
	 * @param sort
	 * @param dir
	 * @param filtros
	 * @param cspId
	 * @param inputFieldTypesId
	 * @param requestRspDataTypeId
	 * @return
	 */
	public String getSelectFilterByCsp(int inicio, int numRegistros, String sort, String dir, Vector<FiltroRDHI> filtros, int cspId, int inputFieldTypesId, int requestRspDataTypeId, int serviceId)
	{
		select = "select "+TABLA+".* from "+TABLA+
				" INNER JOIN (select UNIQUE(CATALOGUE_REQUESTS.SERVICE_BLOCK_ID) from CATALOGUE_REQUESTS" +
				" INNER JOIN (SELECT CR_ID FROM CSP_IMPLEMENTS_CR WHERE CSP_ID = "+cspId+" AND CR_IMPLEMENTED = 1) CRCSP ON CATALOGUE_REQUESTS.CR_ID = CRCSP.CR_ID where 1=1";
		
		//Anadimos los filtros si estos campos tienen valores validos
		if (inputFieldTypesId != -1)
			select += " AND CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID = "+inputFieldTypesId;
		if (requestRspDataTypeId!= -1)
			select += " AND CATALOGUE_REQUESTS.REQ_RSP_DATA_TYPE_ID = "+requestRspDataTypeId;
		if (serviceId!= -1)
			select += " AND CATALOGUE_REQUESTS.SERVICE_ID = "+serviceId;
		
		//Anadir filtro serviceId antes del parentesis
		select += ") SCR ON SERVICE_BLOCKS.SERVICE_BLOCK_ID = SCR.SERVICE_BLOCK_ID";

		select+=" where 1=1 AND SERVICE_ID = "+serviceId;
		if(filtros!=null && !filtros.isEmpty())
		{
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
		
		log.infoLog("CustomServiceBlocksDAO.getSelectFilterByCsp(): "+select);
		return select;
	}
}
