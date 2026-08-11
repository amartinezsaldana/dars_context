<#assign primaryKey = pojo.getIdentifierProperty()>

public static final String TABLA="${clazz.table.name}";
public static final String ALIAS="${clazz.table.name?lower_case}";
public static final String PRIMARY_KEY_COLUMN_NAME="${pojo.getPropertyName(primaryKey)}";

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}
public String getPkColumnName(){return PRIMARY_KEY_COLUMN_NAME;}