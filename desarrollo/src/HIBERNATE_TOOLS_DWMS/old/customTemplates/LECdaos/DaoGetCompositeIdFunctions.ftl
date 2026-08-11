<#assign properties = pojo.getAllPropertiesIterator()>

/**
* Método que devuelve el where de todos los ids para la clave compuesta
* 
* @return Where para añadir a las querys que requeiran de un id.
*/
public String getCompositeIdWhereWithAlias() {

	<@compress single_line=true>
	String where = "
	<#list properties as x>
	
	"+ALIAS+".${pojo.getPropertyName(x)} = :${pojo.getPropertyName(x)}<#if x_has_next> AND </#if>
	
		
	</#list>
	";
	</@compress>
	return where;
}
<#assign properties = pojo.getAllPropertiesIterator()>

/**
* Método que devuelve el where de todos los ids para la clave compuesta
* 
* @return Where para añadir a las querys que requeiran de un id.
*/
public String getCompositeIdWhereWithoutAlias() {

	<@compress single_line=true>
	String where = "
	<#list properties as x>
	
	${pojo.getPropertyName(x)} = :${pojo.getPropertyName(x)}<#if x_has_next> AND </#if>
	
		
	</#list>
	";
	</@compress>
	return where;
}

<#assign properties = pojo.getAllPropertiesIterator()>

/**
* Método que devuelve el update de todos los ids para la clave compuesta
* 
* @return Where para añadir a las querys que requeiran de un id.
*/
public String getCompositeIdUpdateWithoutAlias() {

	<@compress single_line=true>
	String where = "
	<#list properties as x>
	
	${pojo.getPropertyName(x)} = :${pojo.getPropertyName(x)}<#if x_has_next> , </#if>
	
		
	</#list>
	";
	</@compress>
	return where;
}

<#assign properties = pojo.getAllPropertiesIterator()>

/**
* Método que devuelve el where de todos los ids para la clave compuesta
* 
* @return Where para añadir a las querys que requeiran de un id.
*/
public String getCompositeIdParamsList() {

	<@compress single_line=true>
	String list = "
	<#list properties as x>
	${pojo.getPropertyName(x)}<#if x_has_next>,</#if>
	</#list>
	";
	</@compress>
	return list;
}

<#assign properties = pojo.getAllPropertiesIterator()>

/**
* Método que devuelve el where de todos los ids para la clave compuesta
* 
* @return Where para añadir a las querys que requeiran de un id.
*/
public String getCompositeIdBindParamsList() {

	<@compress single_line=true>
	String list = "
	<#list properties as x>
	:${pojo.getPropertyName(x)}<#if x_has_next>,</#if>
	</#list>
	";
	</@compress>
	return list;
}
