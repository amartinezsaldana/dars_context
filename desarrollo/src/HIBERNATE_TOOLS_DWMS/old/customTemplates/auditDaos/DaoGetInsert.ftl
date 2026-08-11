<#assign properties = pojo.getAllPropertiesIterator()>

/**
* Método que devuelve la query necesaria para la inserción de un objeto de
* esta clase.
* @return Consulta sql por la que insertará el objeto en base de datos.
*/
public String getInsert() {
	<@compress single_line=true>
	insert = "Insert into "+TABLA+" (  
	<#list properties as x>  
	${pojo.getPropertyName(x)}<#if x_has_next>,</#if>  
	</#list>
	) 
	Values (    
	<#foreach property in pojo.getAllPropertiesIterator()>
	<#switch pojo.getJavaTypeName(property,jdk5)>
	  <#case "int">
	  	'"+this.get${pojo.getPropertyName(property)}()+"'<#if property_has_next>,</#if>  
	    <#break>
	  <#case "String">
	  '"+escapeString(this.get${pojo.getPropertyName(property)}())+"'<#if property_has_next>,</#if>    
	    <#break>
	  <#case "Date">
	  "+Utiles.insertDateOracle(this.get${pojo.getPropertyName(property)}())+"<#if property_has_next>,</#if>    
	    <#break>
	  <#default>
	    '"+this.get${pojo.getPropertyName(property)}()+"'<#if property_has_next>,</#if>     
	</#switch>
	</#foreach> 
	)";    
	</@compress>
	return insert;
}

