package customDaos;

import hibernateDaos.LeaDepartmentMappingDAO;

public class CustomLeaDeparmentDAO extends LeaDepartmentMappingDAO {

	public String getQuerySelectByOrganizationStr(String userOrg){
		String query = "SELECT * FROM LEA_DEPARTMENT_MAPPING WHERE USER_ORGANIZATION = '"+userOrg+"' ";
		return query;
	}

}
