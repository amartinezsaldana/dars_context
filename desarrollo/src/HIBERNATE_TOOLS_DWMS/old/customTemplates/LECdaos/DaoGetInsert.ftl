<#assign primaryKey = pojo.getIdentifierProperty()>
<#assign properties = pojo.getAllPropertiesIterator()>


/**
* Método que devuelve la query necesaria para la inserción de un objeto de
* esta clase sin utilizar los ids. Esta query esta pensada para las tablas que tienen
* una clave secuencial autogenerada. no enviamos el id y es la bd la que la genera
* 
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

<#assign properties = pojo.getAllPropertiesIterator()>

/**
* Método que devuelve la query necesaria para la inserción de un objeto de
* esta clase incluyendo el insert del ID.
* @return Consulta sql por la que insertará el objeto en base de datos.
*/
public String getInsertWithId() {
	<@compress single_line=true>
	insert = "Insert into "+TABLA+" (  
	<#list properties as y>  
	<#if y.isComposite()>
	"+${y.name}.getCompositeIdParamsList()+"<#if y_has_next>,</#if>
	<#else>
	${pojo.getPropertyName(y)}<#if y_has_next>,</#if>
	</#if>  
	</#list>
	) 
	Values (    
	<#foreach prop in pojo.getAllPropertiesIterator()>
	<#if prop.isComposite()>
	"+${prop.name}.getCompositeIdBindParamsList()+"<#if prop_has_next>,</#if>
	<#else>
	:${pojo.getPropertyName(prop)}<#if prop_has_next>,</#if> 
	</#if>
	</#foreach> 
	)";    
	</@compress>
	return insert;
}