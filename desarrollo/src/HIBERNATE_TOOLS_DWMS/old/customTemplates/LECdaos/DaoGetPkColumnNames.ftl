<#assign primaryKey = pojo.getIdentifierProperty()>

/**
* 
* @return 
*/
public String[] getPkColumnNames() {

	<#if primaryKey.isComposite()>
	String[] var = ${primaryKey.name}.getCompositePkColumnNames();
	<#else>
	String[] var = {"${pojo.getPropertyName(primaryKey)}"};
	</#if>
	return var;
}