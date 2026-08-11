<#switch pojo.getJavaTypeName(property, jdk5)>
			  <#case "int">
			    return ${property.name};
			    <#break>
			  <#case "String">
			 	 return Utiles.esNulo(${property.name});
			    <#break>
			  <#default>
			     return ${property.name};
		</#switch>

