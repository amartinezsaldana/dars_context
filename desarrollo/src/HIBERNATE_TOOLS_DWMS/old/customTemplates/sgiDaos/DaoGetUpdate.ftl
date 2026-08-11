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
	ALIAS+".${pojo.getPropertyName(x)}= :${pojo.getPropertyName(x)} <#if x_has_next>,</#if>"+
	</#list> 
	" where "+ALIAS+".${pojo.getPropertyName(primaryKey)}= :${pojo.getPropertyName(primaryKey)}";
	return update;
}

