<#assign primaryKey = pojo.getIdentifierProperty()>

/**
* Método que devuelve la query necesaria para la eliminación de un objeto de
* esta clase.
* @return Consulta sql por la que borrará el objeto en base de datos.
*/
public String getDelete() {
	<@compress single_line=true>
	delete = "Delete from "+TABLA+"  where 
	<#if primaryKey.isComposite()>
	"+${primaryKey.name}.getCompositeIdWhereWithoutAlias()+"
	<#else>
	${pojo.getPropertyName(primaryKey)}=:${pojo.getPropertyName(primaryKey)}
	</#if>
	";  
	</@compress>
	
	return delete;
}

