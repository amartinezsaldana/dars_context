/**
* 
* @return 
*/
public MapSqlParameterSource  getCompositeSqlParameterSource() {
	MapSqlParameterSource  namedParameters = new MapSqlParameterSource();


	<#foreach property in pojo.getAllPropertiesIterator()>
	namedParameters.addValue("${property.name}", get${pojo.getPropertyName(property)}());
	</#foreach> 
	
	return namedParameters;
}