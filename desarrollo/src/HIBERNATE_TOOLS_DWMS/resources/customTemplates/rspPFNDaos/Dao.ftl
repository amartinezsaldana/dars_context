// Generated ${date} by Hibernate Tools ${version}
package hibernateRspWithControlDaos;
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

<#include "DaoGetInsert.ftl"/>

<#include "DaoGetDelete.ftl"/>

<#include "DaoGetSelect.ftl"/>

<#include "DaoGetUpdate.ftl"/>

<#include "DaoGetFiltro.ftl"/> 

<#include "DaoToBean.ftl"/>

<#else>
<#include "DaoInterfacePropertyAccessors.ftl"/>

</#if>
<#include "DaoExtraClassCode.ftl"/>

}
</#assign>

${pojo.generateImports()}
${classbody}

