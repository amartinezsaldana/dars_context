<#assign primaryKey = pojo.getIdentifierProperty()>
/**
* Funcion quedevolverá la estructura necesaria para poder realizar las querys a través de spring
* No deberíamos utilizarla manualmente nunca
* 
* @return 
*/
protected SqlParameterSource  getSqlParameterSource() {
	<#if primaryKey.isComposite()>
		MapSqlParameterSource namedParameters = ${primaryKey.name}.getCompositeSqlParameterSource();
		<#foreach property in pojo.getAllPropertiesIterator()>
		<#if property != primaryKey>
		namedParameters.addValue("${property.name}", get${pojo.getPropertyName(property)}());
		</#if>
		</#foreach> 
	<#else>
		SqlParameterSource namedParameters = new BeanPropertySqlParameterSource(this);
	</#if>
	return namedParameters;
}