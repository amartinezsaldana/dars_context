<#assign primaryKey = pojo.getIdentifierProperty()>
/**
* Método que devuelve la query necesaria para la selección de un objeto de
* esta clase.
* @return Consulta sql por la que se seleccionará el objeto en base de datos.
*/
public String getSelect() {
	<@compress single_line=true>
	select = "Select "+ALIAS+".* from "+TABLA+" "+ALIAS+"  where "+ALIAS+".${pojo.getPropertyName(primaryKey)}='"+this.get${pojo.getPropertyName(primaryKey)}()+"'";  
	</@compress>
	
	return select;
}