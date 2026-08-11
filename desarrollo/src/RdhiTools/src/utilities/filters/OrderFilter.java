package utilities.filters;

/**
 * Clase para procesa la ordenacion de los componentes ExtJs
 * @author DARS
 *
 */
public class OrderFilter {

	private String propertyColumn;
	private String direction;
	private String dbTable;
	
	public String getPropertyColumn() {
		return propertyColumn;
	}
	public void setPropertyColumn(String propertyColumn) {
		this.propertyColumn = propertyColumn;
	}
	public String getDirection() {
		return direction;
	}
	public void setDirection(String direction) {
		this.direction = direction;
	}
	public String getDbTable() {
		return dbTable;
	}
	public void setDbTable(String dbTable) {
		this.dbTable = dbTable;
	}
}
