/**
* 
* @return 
*/
public String[] getCompositePkColumnNames() {
	<@compress single_line=true>
	String[] var = {
	<#foreach property in pojo.getAllPropertiesIterator()>
	"${pojo.getPropertyName(property)}"<#if property_has_next>,</#if>
	</#foreach> 
	};
	</@compress>
	return var;
}