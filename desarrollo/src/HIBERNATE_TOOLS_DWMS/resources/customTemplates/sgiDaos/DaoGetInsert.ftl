<#assign primaryKey = pojo.getIdentifierProperty()>
<#assign properties = pojo.getAllPropertiesIterator()>
<#assign propertiesId = pojo.getAllPropertiesIterator()>

/**
* Método que devuelve la query necesaria para la inserción de un objeto de
* esta clase.
* @return Consulta sql por la que insertará el objeto en base de datos.
*/
public String getInsert() {
	<@compress single_line=true>
	insert = "Insert into "+TABLA+" (  
	<#list properties as x>
	<#if x != primaryKey>
	${pojo.getPropertyName(x)}<#if x_has_next>,</#if>
	</#if>
		
	</#list>
	)
	Values (    
	<#foreach property in pojo.getAllPropertiesIterator()>
	<#if property != primaryKey>
	:${pojo.getPropertyName(property)}<#if property_has_next>,</#if>
	</#if>
		 
	</#foreach> 
	)";    
	</@compress>
	return insert;
}


public String getInsertWithId() {
	<@compress single_line=true>
	insert = "Insert into "+TABLA+" (  
	<#list propertiesId as y>  
	${pojo.getPropertyName(y)}<#if y_has_next>,</#if>  
	</#list>
	) 
	Values (    
	<#foreach property in pojo.getAllPropertiesIterator()>
	:${pojo.getPropertyName(property)}<#if property_has_next>,</#if> 
	</#foreach> 
	)";    
	</@compress>
	return insert;
}
