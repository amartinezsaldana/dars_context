package customDaos;

import java.util.Vector;

import utilities.FiltroRDHI;
import hibernateDaos.InputFieldTypesDAO;

public class CustomInputFieldTypesDAO extends InputFieldTypesDAO {

	public static final String TABLA = "INPUT_FIELD_TYPES";
	public static final String ALIAS = "input_field_types";
	
	/**
	 * Método que devuelve aquellos inputFieldType que se relacionan con el servicio pasado por parámetro.
	 */
	public String getSelectInputFieldTypeByServiceId(int serviceId, Vector<FiltroRDHI> filtros){
		String select ="SELECT DISTINCT "+TABLA+".* FROM "+ TABLA +" JOIN CATALOGUE_REQUESTS "+ 
				"ON "+TABLA +".IN_FIELD_TYPE_ID = CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID"+
				" WHERE CATALOGUE_REQUESTS.SERVICE_ID = "+ serviceId ; 
		
		/*Añadimos el filtrado del combo si hemos escrito algún valor sobre el*/
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}
		
		return select;		
	}
	
	
	public String getSelectInputFieldByConfig(int serviceId, Vector<FiltroRDHI> filtros, int moduleId){
		String select ="SELECT DISTINCT "+TABLA+".* FROM "+ TABLA +" JOIN CATALOGUE_REQUESTS "+ 
				"ON "+TABLA +".IN_FIELD_TYPE_ID = CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID"+
				" JOIN CO005_MODULE_INPUT_CONFIG ON  "+
				TABLA +".IN_FIELD_TYPE_ID = CO005_MODULE_INPUT_CONFIG.CO005_INPUT_ID "+
				" AND CO005_MODULE_INPUT_CONFIG.CO005_CO003_ID = "  +moduleId+
				" AND CO005_MODULE_INPUT_CONFIG.CO005_IMPLEMENTS = " + 1 +
				" WHERE CATALOGUE_REQUESTS.SERVICE_ID = "+ serviceId ; 
		
		/*Añadimos el filtrado del combo si hemos escrito algún valor sobre el*/
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}
		
		return select;		
	}
}
