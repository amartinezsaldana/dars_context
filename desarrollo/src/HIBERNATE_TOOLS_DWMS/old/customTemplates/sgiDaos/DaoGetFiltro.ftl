<#assign properties = pojo.getAllPropertiesIterator()>
public String getFiltro(String filtro){
	return " where <#rt>
	<#list properties as x>
	  "+ALIAS+".${pojo.getPropertyName(x)} like '%"+filtro+"%' <#if x_has_next>or</#if><#t>
	</#list>";  <#t>
} <#t>

