<#assign primaryKey = pojo.getIdentifierProperty()>
<#assign properties = pojo.getAllPropertiesIterator()>


/**
* Método que devuelve la query necesaria para la actualización de un objeto de
* esta clase.
* @return Consulta sql por la que actualizará el objeto en base de datos.
*/
public String getUpdate() {

	update = "Update "+TABLA+" "+ALIAS+" set "+ 
	<#list properties as x>
	<#if x != primaryKey>
	ALIAS+".${pojo.getPropertyName(x)}= :${pojo.getPropertyName(x)} <#if x_has_next>,</#if>"+
	<#else>
	<#if primaryKey.isComposite()>
	${primaryKey.name}.getCompositeIdUpdateWithoutAlias()+"<#if x_has_next>,</#if>"+
	<#else>
	ALIAS+".${pojo.getPropertyName(primaryKey)}=:${pojo.getPropertyName(primaryKey)}<#if x_has_next>,</#if>" +
	</#if>
	</#if>
	</#list> 
	<@compress single_line=true>
	" where 
	<#if primaryKey.isComposite()>
	"+${primaryKey.name}.getCompositeIdWhereWithAlias()+"
	<#else>
	"+ALIAS+".${pojo.getPropertyName(primaryKey)}=:${pojo.getPropertyName(primaryKey)}
	</#if>
	";   
	</@compress>
	return update;
}

