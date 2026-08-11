<#if "${pojo.getDeclarationName()?substring(pojo.getDeclarationName()?length-2,pojo.getDeclarationName()?length)}" != "ID">
private static final long serialVersionUID = 1L;
</#if>

public static final String TABLA="${clazz.table.name}";
public static final String ALIAS="${clazz.table.name?lower_case}";

<#if "${pojo.getDeclarationName()?substring(pojo.getDeclarationName()?length-3,pojo.getDeclarationName()?length)}" == "DAO"
&& "${pojo.getDeclarationName()?substring(pojo.getDeclarationName()?length-2,pojo.getDeclarationName()?length)}" != "ID">

<#assign primaryKey = pojo.getIdentifierProperty()>
public static final String PRIMARY_KEY_COLUMN_NAME="${pojo.getPropertyName(primaryKey)}";

</#if>

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}

<#if "${pojo.getDeclarationName()?substring(pojo.getDeclarationName()?length-3,pojo.getDeclarationName()?length)}" == "DAO"
&& "${pojo.getDeclarationName()?substring(pojo.getDeclarationName()?length-2,pojo.getDeclarationName()?length)}" != "ID">
public String getPkColumnName() {return PRIMARY_KEY_COLUMN_NAME;}
</#if>