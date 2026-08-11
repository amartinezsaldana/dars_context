public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
		<#foreach property in pojo.getAllPropertiesIterator()>
			<#switch pojo.getJavaTypeName(property, jdk5)>
				  <#case "int">
				    try{
				    	${pojo.getPropertyName(property)} = Utiles.getParameterInt(req,"${pojo.getPropertyName(property)}"+Utiles.esNulo(sufix),0);
				    }
					catch(ParamRequestException e)
					{
						throw new RdhiBeanException(e.getMessage());
					}
				    <#break>
				  <#case "String">
				    ${pojo.getPropertyName(property)} = Utiles.getParameter(req,"${pojo.getPropertyName(property)}"+Utiles.esNulo(sufix));
				    <#break>
				  <#case "Date">
				  	try{
				  		${pojo.getPropertyName(property)} = Utiles.getParameterDate(req,"${pojo.getPropertyName(property)}"+Utiles.esNulo(sufix));
				  	}catch(ParamRequestException e){
						throw new RdhiBeanException(e.getMessage());
					}
				    <#break>
				   <#case "Blob">
				   try
					{
				  		${pojo.getPropertyName(property)} = Utiles.getParameterBlob(req,"${pojo.getPropertyName(property)}"+Utiles.esNulo(sufix));
				  	}catch(ParamRequestException e)	{
						throw new RdhiBeanException(e.getMessage());
					}
				    <#break>
				  <#default>
				    ${pojo.getPropertyName(property)} = Utiles.getParameter(req,"${pojo.getPropertyName(property)}"+Utiles.esNulo(sufix));
			</#switch>
			</#foreach>
}
	
	