package utilities.filters;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import utilities.Utiles;
import utilities.constants.DBConstants;

/**
 * Clase para gestionar la generacion y el mapeo de los filtros.
 * @author DARS
 *
 */
public class FilterUtilities {

	/**
	 * Metodo que recupera los datos de filtrado de los componentes tipo grid. Devuelve objetos de tipo filtro -> FilterObject
	 * @param req
	 * @return
	 * @throws Exception
	 */
	public static ArrayList<FilterObject> loadFilterFromGrid(HttpServletRequest req) throws Exception{

		ArrayList <FilterObject> listaFiltros = new ArrayList<FilterObject>();
		String property;
		String dbTable;
		JSONArray arrayFilters;
		//Obtenemos los filtros de req, cambio para adaptarnos al filtrado en HttpServletRequest en ExtJS5
		String filtrosReq = Utiles.getParameter(req,"filter");

		if (filtrosReq != null && !filtrosReq.isEmpty())
		{
			//Guardamos los filtros en un JSONArray
			arrayFilters = (JSONArray) JSONSerializer.toJSON(filtrosReq);

			//Por cada objeto filtro de la lista seteamos sus valores.
			for(Object obj : arrayFilters){
				FilterObject filter = new FilterObject();
				JSONObject itemObj = JSONObject.fromObject(obj);
				property = (String)itemObj.get("property");
				dbTable = (String) itemObj.get("dbTable");
				filter.setComparation((String)itemObj.get("operator"));
				filter.setPropertyColumn(property);
				filter.setValue(String.valueOf(itemObj.get("value")));
				//Formamos el nombre del bind param
				filter.setBindParam(DBConstants.DOUBLE_DOTS+DBConstants.LOW_BAR+property);				
				if(dbTable != null && !dbTable.isEmpty()){
					filter.setDbTable(dbTable);
					filter.setAlias(dbTable.toLowerCase());
					//Formamos el nombre del bind param junto con el nombre de la tabla.
					filter.setBindParam(DBConstants.DOUBLE_DOTS+dbTable+DBConstants.LOW_BAR+property);
				}
				filter.setType((String)itemObj.get("type"));				
				//Propiedad que almacenaremos en el hashMap de datos para mapear contra los bindParams del filtrado
				//filter.setHashPropertyName(dbTable+DBConstants.LOW_BAR+property);
				
				//Si se trata de una fecha de tipo dbdate y tiene el operador = se crearan 2 filtros con la hora inicial y final
				//Esto es necesario para poder comparar la cadena que viene en formato d/m/y con la de BBDD en formato d/m/y h:m:s
				if(filter.getType().equals(FilterObject.DBDATE) && filter.getComparation().equals(FilterObject.IGUAL)) {
					FilterObject startFilter = filter.copyFilter(filter);
					FilterObject endFilter = filter.copyFilter(filter);
					
					//Modificamos el filtro inicial para ponerle la hora a 00:00:00 y el operador a >=
					startFilter.setValue(startFilter.getValue() + " 00:00:00");
					startFilter.setComparation(FilterObject.MAYOR_IGUAL);
					
					//Modificamos el filtro final para ponerle la hora a 23:59:59 y el operador a <=
					endFilter.setValue(endFilter.getValue() + " 23:59:59");
					endFilter.setComparation(FilterObject.MENOR_IGUAL);
					
					listaFiltros.add(startFilter);
					listaFiltros.add(endFilter);
				}else {
					listaFiltros.add(filter);
				}
			}
		}

		return listaFiltros;
	}

	/**
	 * Metodo que recupera los datos de los filtros de los componentes tipo combo
	 * @param req
	 * @return
	 * @throws Exception
	 */
	public static ArrayList<FilterObject> loadFilterFromCombos(HttpServletRequest req) throws Exception{
		ArrayList <FilterObject> listaFiltros = new ArrayList<FilterObject>();
		FilterObject filter = new FilterObject();

		//Si llamamos al servlet para cargar combos, el filtro es "query"
		//el valor de la query es el valor por el que filtramos el combo.
		String query = Utiles.getParameter(req, "query", null);

		String campo_query = Utiles.getParameter(req, "campo_query", null);

		if(query!=null){
			String property = campo_query;

			filter.setComparation(FilterObject.LIKE);
			filter.setPropertyColumn(property);
			filter.setValue(query);
			filter.setDbTable(Utiles.getParameter(req, "dbTable"));
			filter.setAlias(Utiles.getParameter(req, "dbTable").toLowerCase());
			filter.setType(Utiles.getParameter(req, "type"));
			filter.setBindParam(DBConstants.DOUBLE_DOTS+property);

			listaFiltros.add(filter);
		}

		return listaFiltros;
	}

	
	/**
	 * Método para cargar el objeto filtro que nos llegue en la request desde frontEnd
	 * @param req
	 * @return
	 * @throws Exception
	 */
	public static ArrayList<FilterObject> loadRequestFilter(HttpServletRequest req) throws Exception{
		ArrayList <FilterObject> listaFiltros = new ArrayList<FilterObject>();
		JSONArray arrayFilters;
		//Obtenemos los filtros de req, cambio para adaptarnos al filtrado en HttpServletRequest en ExtJS6
		String filtrosReq = Utiles.getParameter(req,"filter");

		if (filtrosReq != null && !filtrosReq.isEmpty())
		{
			//Guardamos los filtros en un JSONArray
			arrayFilters = (JSONArray) JSONSerializer.toJSON(filtrosReq);

			//Por cada objeto filtro de la lista seteamos sus valores.
			for(Object obj : arrayFilters){
				FilterObject filter = new FilterObject();
				JSONObject itemObj = JSONObject.fromObject(obj);
				String property = (String)itemObj.get("property");
				String dbTable = (String) itemObj.get("dbTable");
				filter.setComparation((String)itemObj.get("operator"));
				filter.setPropertyColumn(property);
				filter.setValue(String.valueOf(itemObj.get("value")));
				//Formamos el nombre del bind param
				filter.setBindParam(DBConstants.DOUBLE_DOTS+property);	
				filter.setDbTable(dbTable);
				filter.setType((String)itemObj.get("type"));
				
				listaFiltros.add(filter);
			}
		}

		return listaFiltros;
	}
	
	/**
	 * Método para montar el filtro de paginacion de las queries
	 * @param req
	 * @return
	 * @throws Exception
	 */
	public static PaginationFilter loadPaginFilter(HttpServletRequest req)throws Exception{

		PaginationFilter pagination = new PaginationFilter();

		int inicio = Utiles.getParameterInt(req, "start", 0);
		int limit = Utiles.getParameterInt(req, "limit", -1);

		pagination.setInit(inicio);
		//El limite es la suma del inicio y el fin (donde fin es el numero de registros de la paginacion)
		pagination.setLimit(inicio+limit);

		return pagination;
	}

	/**
	 * Metodo para montar el filtro de ordenacion para las queries
	 * @param req
	 * @return
	 * @throws Exception
	 */
	public static OrderFilter loadOrderFilter(HttpServletRequest req)throws Exception{

		/*Es necesario que los stores tengan definidos los sorters para que esto funcione correctamente.*/
		OrderFilter ordenation = new OrderFilter();
		String jsonSort = Utiles.getParameter(req, "sort", null);	
		
		if(jsonSort !=null && !jsonSort.isEmpty()){
			JSONArray auxJsonArray = new JSONArray();
			auxJsonArray = JSONArray.fromObject(jsonSort);

			JSONObject jsonData = auxJsonArray.getJSONObject(0);
			/*String sort = Utiles.getParameter(req, "sort", null);
			String dir = Utiles.getParameter(req, "dir", null);*/
			String sort = jsonData.getString("property");
			String dir = jsonData.getString("direction");
			ordenation.setDirection(dir);
			ordenation.setPropertyColumn(sort);
		}

		return ordenation;
	}

}
