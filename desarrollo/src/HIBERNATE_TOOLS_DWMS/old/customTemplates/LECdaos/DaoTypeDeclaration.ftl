<#include "Ejb3TypeDeclaration.ftl"/>
<#if "${pojo.getDeclarationName()?substring(pojo.getDeclarationName()?length-2,pojo.getDeclarationName()?length)}" == "ID">
${pojo.getClassModifiers()} ${pojo.getDeclarationType()} ${pojo.getDeclarationName()}

<#elseif "${pojo.getDeclarationName()?substring(pojo.getDeclarationName()?length-3,pojo.getDeclarationName()?length)}" == "DAO">
import utilities.DAOs.AbstractDAO;

${pojo.getClassModifiers()} ${pojo.getDeclarationType()} ${pojo.getDeclarationName()} extends AbstractDAO
</#if>