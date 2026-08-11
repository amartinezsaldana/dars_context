// Generated ${date} by Hibernate Tools ${version}
package ${packageBeans};

<#assign classbody>
<#include "BeanImports.ftl"/>
<#include "BeanTypeDeclaration.ftl"/> {

<#if !pojo.isInterface()>
<#include "BeanFields.ftl"/>

<#include "BeanConstructors.ftl"/>
   
<#include "BeanPropertyAccessors.ftl"/>

<#include "BeanToString.ftl"/>

<#include "BeanEqualsHashcode.ftl"/>

<#else>
<#include "BeanInterfacePropertyAccessors.ftl"/>

</#if>
<#include "BeanExtraClassCode.ftl"/>
}
</#assign>

${pojo.generateImports()}
${classbody}

