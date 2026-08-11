package customDaos;

import java.sql.ResultSet;
import java.util.ArrayList;

import utilities.Utiles;

import dao.AbstractRdhiDAO;
import exceptions.RdhiDAOException;


public class CustomInputFieldsDAO extends AbstractRdhiDAO {


	public String getDeleteQueryFromInputFields(ArrayList<String> listaIds ,String tabla,String columna) throws Exception{

		String lista = Utiles.formatListToString(listaIds);

		String query="DELETE FROM "+ tabla +" WHERE "+ columna+" IN ("+lista+")" ;
		return query;
	}

	@Override
	public void load(ResultSet r) throws RdhiDAOException {		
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
		return null;
	}
	
	public String getDeleteQueryFromInputFields(String id ,String tabla,String columna) throws Exception{

		String query="DELETE FROM "+ tabla +" WHERE "+ columna+" = "+ id;
		return query;
	}
	
	public String getSelectByInputFieldId(int inputFieldId) {
		String select ="select INPUT_FIELD_TYPE_ID from INPUT_FIELDS where INPUT_FIELDS.INPUT_FIELD_ID = " + inputFieldId;
		return select;
	}
}
