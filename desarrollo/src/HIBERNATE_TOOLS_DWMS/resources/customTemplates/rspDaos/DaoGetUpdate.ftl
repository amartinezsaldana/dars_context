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
	<#switch pojo.getJavaTypeName(x, jdk5)>
	  <#case "int">
	  	ALIAS+".${pojo.getPropertyName(x)}='"+this.get${pojo.getPropertyName(x)}()+"'<#if x_has_next>,</#if>"+
	  	   
	    <#break>
	  <#case "String">  
	   ALIAS+".${pojo.getPropertyName(x)}='"+escapeString(this.get${pojo.getPropertyName(x)}())+"'<#if x_has_next>,</#if> "+
	    
	    <#break>
	  <#default>  
	   ALIAS+".${pojo.getPropertyName(x)}='"+this.get${pojo.getPropertyName(x)}()+"'<#if x_has_next>,</#if>"+
	      
	</#switch>
	</#list> 
	" where "+ALIAS+".${pojo.getPropertyName(primaryKey)}='"+this.get${pojo.getPropertyName(primaryKey)}()+"' ";
	return update;
}

