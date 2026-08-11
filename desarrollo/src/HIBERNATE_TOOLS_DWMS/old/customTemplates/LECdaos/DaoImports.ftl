<#if "${pojo.getDeclarationName()?substring(pojo.getDeclarationName()?length-3,pojo.getDeclarationName()?length)}" == "DAO">
import ${packageBeans}.${pojo.getDeclarationName()?substring(0,pojo.getDeclarationName()?length-3)}Bean;
import org.apache.commons.beanutils.BeanUtils;

<#if pojo.getIdentifierProperty().isComposite()>
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
<#else>
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
</#if>
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
<#elseif "${pojo.getDeclarationName()?substring(pojo.getDeclarationName()?length-2,pojo.getDeclarationName()?length)}" == "ID">
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
</#if>


import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import utilities.constants.DBConstants;
//import utilities.WriteLog;