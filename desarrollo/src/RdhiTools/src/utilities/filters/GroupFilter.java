package utilities.filters;

import java.util.ArrayList;

public class GroupFilter {
	private String direction;
	//Se guarda como clave el nombre de la columna y como valor la tabla
	private ArrayList<GroupByObject> groupByList;
	
	public String getDirection() {
		return direction;
	}
	public void setDirection(String direction) {
		this.direction = direction;
	}
	public ArrayList<GroupByObject> getGroupByList() {
		return groupByList;
	}
	public void setGroupByList(ArrayList<GroupByObject> groupByList) {
		this.groupByList = groupByList;
	}
}
