package customDaos;

import hibernateDaos.Hi1CatalogueRequestsDAO;

public class CustomHi1CatalogueRequestsDAO extends Hi1CatalogueRequestsDAO {

	
	public String getCrId(int fileTypeId, int inputFieldTypeId, int intCritId) {
		
		String select = "select * from HI1_CATALOGUE_REQUESTS where " +
				" HI1_FILE_TYPE_ID = '" + fileTypeId + "'  and " +
				" INPUT_FIELD_TYPE_ID = '" + inputFieldTypeId + "' and " +
				" INTERCEPTION_CRITERIA_ID = '" + intCritId + "' ";
				;
		
		return select;
	}
	
}
