package customDaos;

import java.sql.ResultSet;

import utilities.constants.Hi1Constants;

import exceptions.RdhiDAOException;
import hibernateDaos.Hi1InputFieldValuesDAO;

public class CustomHi1InputFieldValuesDAO extends Hi1InputFieldValuesDAO {
	
	public String INPUT_FIELD_VALUE;
	public int INTERCEPTION_CRITERIA_ID;
	
	public String getINPUT_FIELD_VALUE() {
		return INPUT_FIELD_VALUE;
	}

	public void setINPUT_FIELD_VALUE(String iNPUT_FIELD_VALUE) {
		INPUT_FIELD_VALUE = iNPUT_FIELD_VALUE;
	}
	
	public int getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;
	}

	public void setINTERCEPTION_CRITERIA_ID(int iNTERCEPTION_CRITERIA_ID) {
		INTERCEPTION_CRITERIA_ID = iNTERCEPTION_CRITERIA_ID;
	}
	
	public String getInputFieldValue(int inputFieldId) {
		
		String select = "select " +
				"HI1_INPUT_FIELD_VALUES.INPUT_FIELD_VALUE AS IN_FIELD_VALUE, " +
				"HI1_INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_VALUE AS IN_FIELD_TELEPHONY_VALUE, " +
				"HI1_INPUT_FIELD_VALUES.INTERCEPTION_CRITERIA_ID AS INT_CRIT_ID, " +
				"HI1_INPUT_FIELD_TELEPHONY.INTERCEPTION_CRITERIA_ID AS INT_CRIT_TELEPHONY_ID " +
				"from HI1_REQUESTS " +
				"left outer join HI1_INPUT_FIELD_VALUES on HI1_REQUESTS.INPUT_FIELD_ID = HI1_INPUT_FIELD_VALUES.INPUT_FIELD_ID " +
				"left outer join HI1_INPUT_FIELD_TELEPHONY on HI1_REQUESTS.INPUT_FIELD_ID = HI1_INPUT_FIELD_TELEPHONY.HI1_INPUT_FIELD_TELEPHONY_ID " +
				"where HI1_REQUESTS.INPUT_FIELD_ID = ' " + inputFieldId + " ' ";
		
		return select;
	}
	
	public void load(ResultSet r) throws RdhiDAOException {
		
		try {
			
			//Si el INT_CRIT_TELEPHONY_ID tiene valor de fijo o movil, entonces tendremos que coger los valores 
			//devueltos por la query de la tabla de TELEPHONY
			if (r.getInt(Hi1Constants.INT_CRIT_TELEPHONY_ID) == Hi1Constants.INT_CRITERIA_FIJO 
					|| r.getInt(Hi1Constants.INT_CRIT_TELEPHONY_ID) == Hi1Constants.INT_CRITERIA_MOVIL){
					INTERCEPTION_CRITERIA_ID = r.getInt(Hi1Constants.INT_CRIT_TELEPHONY_ID);
					INPUT_FIELD_VALUE = r.getString(Hi1Constants.IN_FIELD_TELEPHONY_VALUE);
			} else {	//Si no lo cogemos de la tabla generica
				if (r.getInt("INT_CRIT_ID") != 0){
					INTERCEPTION_CRITERIA_ID = r.getInt(Hi1Constants.INT_CRIT_ID);
					INPUT_FIELD_VALUE = r.getString(Hi1Constants.IN_FIELD_VALUE);
				}
			}
			
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}
	}

}
