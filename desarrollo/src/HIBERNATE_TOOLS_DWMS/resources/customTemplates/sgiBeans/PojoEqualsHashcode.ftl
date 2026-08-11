<#if !clazz.superclass?exists>   
public boolean compare( ${pojo.getDeclarationName()} Object) throws Exception {
        <#foreach property in pojo.getAllPropertiesIterator()>
        <#--${property.getType().getReturnedClass()}
        ${property.getType().getName()} -->
        <#-- COMENTARIO: comprobamos que el tipo de la propiedad es un int o un String, para compararlos 
        con equals u operador, según corresponda -->
        <#if property.type.name == "string">
           if(!this.get${property.getName()}().equals(Object.get${property.getName()}() ) ){
           		return false;
           }
        </#if>        
        <#if property.type.name == "integer">
        if(this.get${property.getName()}() != Object.get${property.getName()}()){
           		return false;
           }        
        </#if>
		</#foreach> 
        return true;       
    }
<#-- public boolean equals(Object other) {
         if ( (this == other ) ) return true;
		 if ( (other == null ) ) return false;
		 if ( !(other instanceof ${pojo.getDeclarationName()}) ) return false;
		 ${pojo.getDeclarationName()} castOther = ( ${pojo.getDeclarationName()} ) other; 
         
		 return ${pojo.generateEquals("this", "castOther", jdk5)};
   } -->
   
<#--   public int hashCode() {
         int result = 17;
         
<#foreach property in pojo.getAllPropertiesIterator()>         ${pojo.generateHashCode(property, "result", "this", jdk5)}
</#foreach>         return result;
   }   -->
</#if>