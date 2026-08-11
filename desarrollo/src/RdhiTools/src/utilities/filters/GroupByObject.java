package utilities.filters;

public class GroupByObject {
	String tableName;
	String columnName;
	
	public GroupByObject(String columnName, String tableName) {
		super();
		this.tableName = tableName;
		this.columnName = columnName;
	}
	
	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public String getColumnName() {
		return columnName;
	}
	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}
}
