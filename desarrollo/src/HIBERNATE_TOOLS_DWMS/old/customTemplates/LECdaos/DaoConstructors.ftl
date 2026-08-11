<#if "${pojo.getDeclarationName()?substring(pojo.getDeclarationName()?length-3,pojo.getDeclarationName()?length)}" == "DAO"
&& "${pojo.getDeclarationName()?substring(pojo.getDeclarationName()?length-2,pojo.getDeclarationName()?length)}" != "ID">
public ${pojo.getDeclarationName()}() {
	super(${defaultDataSource});
}
</#if>

<#if "${pojo.getDeclarationName()?substring(pojo.getDeclarationName()?length-3,pojo.getDeclarationName()?length)}" == "DAO"
&& "${pojo.getDeclarationName()?substring(pojo.getDeclarationName()?length-2,pojo.getDeclarationName()?length)}" != "ID">
<#--  /** default constructor */ -->
public ${pojo.getDeclarationName()}(String dbConnection) {
super(dbConnection);
}

<#if pojo.needsMinimalConstructor()>	<#-- /** minimal constructor */ -->
public ${pojo.getDeclarationName()}(String dbConnection, ${c2j.asParameterList(pojo.getPropertyClosureForMinimalConstructor(), jdk5, pojo)}) {
super(dbConnection);
<#if pojo.isSubclass() && !pojo.getPropertyClosureForSuperclassMinimalConstructor().isEmpty()>
super(${c2j.asArgumentList(pojo.getPropertyClosureForSuperclassMinimalConstructor())});        
</#if>
<#foreach field in pojo.getPropertiesForMinimalConstructor()>
	this.${field.name} = ${field.name};
</#foreach>
}
</#if>    
<#if pojo.needsFullConstructor()>
<#-- /** full constructor */ -->
public ${pojo.getDeclarationName()}(String dbConnection, ${c2j.asParameterList(pojo.getPropertyClosureForFullConstructor(), jdk5, pojo)}) {
super(dbConnection);
<#if pojo.isSubclass() && !pojo.getPropertyClosureForSuperclassFullConstructor().isEmpty()>
super(${c2j.asArgumentList(pojo.getPropertyClosureForSuperclassFullConstructor())});        
</#if>
<#foreach field in pojo.getPropertiesForFullConstructor()> 
	this.${field.name} = ${field.name};
</#foreach>
}
</#if>    
</#if>


