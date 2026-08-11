// Generated ${date} by Hibernate Tools ${version}
package ${packageDaos};

<#assign classbody>
<#include "DaoImports.ftl"/>

<#include "DaoTypeDeclaration.ftl"/> {

<#if !pojo.isInterface()>
<#include "DaoTablaAlias.ftl"/>

<#include "DaoFields.ftl"/> 

<#include "DaoConstructors.ftl"/>
   
<#include "DaoPropertyAccessors.ftl"/>

<#include "DaoToString.ftl"/>

<#include "DaoEqualsHashcode.ftl"/>

<#include "DaoLoad.ftl"/>

<#-- Comprobamos si la clase que estamos generando es una clase que contiene el id de otra o no -->
<#-- Si contiene el id de otra -->
<#if "${pojo.getDeclarationName()?substring(pojo.getDeclarationName()?length-2,pojo.getDeclarationName()?length)}" == "ID">

<#include "DaoGetCompositeIdPkColumnNames.ftl"/>

<#include "DaoGetCompositeIdFunctions.ftl"/>

<#include "DaoGetCompositeIdSqlParameterSource.ftl"/>

<#elseif "${pojo.getDeclarationName()?substring(pojo.getDeclarationName()?length-3,pojo.getDeclarationName()?length)}" == "DAO">

<#include "DaoGetPkColumnNames.ftl"/>

<#include "DaoGetSqlParameterSource.ftl"/>

<#include "DaoGetInsert.ftl"/>

<#include "DaoGetDelete.ftl"/>

<#include "DaoGetSelect.ftl"/>

<#include "DaoGetUpdate.ftl"/>

<#include "DaoToBean.ftl"/>
</#if>

<#else>
<#include "DaoInterfacePropertyAccessors.ftl"/>

</#if>
<#include "DaoExtraClassCode.ftl"/>

}
</#assign>

${pojo.generateImports()}
${classbody}
