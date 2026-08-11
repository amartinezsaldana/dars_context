public void cargarParametros(HttpServletRequest req, String sufix) throws SilcBeanException{
	try
	{
		<#foreach property in pojo.getAllPropertiesIterator()>
			<#switch pojo.getJavaTypeName(property, jdk5)>
				  <#case "int">
				    ${pojo.getPropertyName(property)} = Utiles.getParameterInt(req,"${pojo.getPropertyName(property)}"+Utiles.esNulo(sufix),0);
				    <#break>
				  <#case "String">
				    ${pojo.getPropertyName(property)} = Utiles.getParameter(req,"${pojo.getPropertyName(property)}"+Utiles.esNulo(sufix));
				    <#break>
				  <#case "Date">
				  	${pojo.getPropertyName(property)} = Utiles.getParameterDate(req,"${pojo.getPropertyName(property)}"+Utiles.esNulo(sufix));
				    <#break>
				   <#case "Blob">
				  	${pojo.getPropertyName(property)} = Utiles.getParameterBlob(req,"${pojo.getPropertyName(property)}"+Utiles.esNulo(sufix));
				    <#break>
				   <#case "float">
				  	${pojo.getPropertyName(property)} = Utiles.getParameterFloat(req,"${pojo.getPropertyName(property)}"+Utiles.esNulo(sufix),0);
				    <#break>
				   <#case "double">
				  	${pojo.getPropertyName(property)} = Utiles.getParameterFloat(req,"${pojo.getPropertyName(property)}"+Utiles.esNulo(sufix),0);
				    <#break>
				  <#default>
				    ${pojo.getPropertyName(property)} = Utiles.getParameter(req,"${pojo.getPropertyName(property)}"+Utiles.esNulo(sufix));
			</#switch>
			</#foreach>
	}
	catch(ParamRequestException e)
	{
		throw new SilcBeanException(e.getMessage());
	}
}
	
	