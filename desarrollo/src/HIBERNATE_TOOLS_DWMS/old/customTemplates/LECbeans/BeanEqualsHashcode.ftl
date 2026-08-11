<#if !clazz.superclass?exists>   
public boolean compare( ${pojo.getDeclarationName()} Object) throws Exception {
	<#foreach property in pojo.getAllPropertiesIterator()>
	<#-- COMENTARIO: comprobamos que el tipo de la propiedad es un int o un String, para compararlos con equals u operador, según corresponda -->
	<#if !property.isComposite()>
	<#if property.type.name == "string">
	   if(!this.get${property.getName()}().equals(Object.get${property.getName()}() ) ){
	   		return false;
	   }
	</#if>        
	<#if property.type.name == "integer" || property.type.name == "long">
	if(this.get${property.getName()}() != Object.get${property.getName()}()){
	   		return false;
	   }        
	</#if>
	<#else>
	<#-- COMENTARIO: si se trata de un id primario entre tablas comparo las clases generadas de id-->
	
	if(!this.get${pojo.getPropertyName(property)}().compare(Object.get${pojo.getPropertyName(property)}())){
		return false;
	}     
    
	</#if>
	</#foreach> 
	return true;       
}
</#if>