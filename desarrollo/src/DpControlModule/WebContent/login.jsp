<%@ page import="utilities.Utiles,utilities.UtilesAesDecript,utilities.UtilesJsonFileReader"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<!-- Metadata -->
<meta charset="utf-8">
<meta http-equiv='cache-control' content='no-cache'>
<meta http-equiv='expires' content='0'>
<meta http-equiv='pragma' content='no-cache'>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8">

<!-- ---------------------------------------------------------------------------------------------------------------------->
<!-- Definitions for extJS 5.0.0 ------------------------------------------------------------------------------------------>
<!-- ---------------------------------------------------------------------------------------------------------------------->

<!-- framework -->
<script type="text/javascript" src="Ext/ext-all.js"></script>

<!-- The default theme -->
<!-- Descomentar para poner el estilo clasico -->
<!-- <script type="text/javascript" src="Ext/ext-theme-classic/ext-theme-classic.js?ver=1.0"></script> -->
<!-- <link rel="stylesheet" type="text/css" href="Ext/ext-theme-classic/resources/ext-theme-classic-all.css?ver=1.0"> -->
<script type="text/javascript" src="Ext/ext-theme-neptune/ext-theme-neptune.js?ver=1.0"></script>
<!-- <link rel="stylesheet" type="text/css" href="Ext/ext-theme-neptune/resources/ext-theme-neptune-all.css?ver=1.0"> -->
<link rel="stylesheet" type="text/css" href="<%=Utiles.getCssColor(Utiles.readConfig("Color", "DwmsConfig"),"Ext/ext-theme-neptune/resources/")%>"> 
<link rel="icon" href="./images/branding/favicon.ico" />

<!-- ext-all-debug.js => Descomentar por si se quiere revisar codigo ExtJS -->
<!-- <script type="text/javascript" src="extjs-5.0.0/ext-all-debug.js"></script> -->

<!-- language -->
<script type="text/javascript" src="Ext/ext-locale/ext-locale-es.js?ver=1.0"></script>

<!-- ---------------------------------------------------------------------------------------------------------------------->

<c:set var="refreshTime">
	<%=Integer.parseInt(Utiles.readConfig("maxSessionTimer", "DwmsConfig"))*60%>
</c:set>

<c:set var="userName">
	<%=UtilesAesDecript.decrypt(request.getParameter("uname"),null)%>
</c:set>

<c:set var="AllowedBrowsers">
	<%=UtilesJsonFileReader.getAllowedBrowsers()%>
</c:set>

<c:set var="UseAllowedBrowsers">
	<%=Boolean.parseBoolean(Utiles.readConfig("UseAlloweBrowsersConfig", "DwmsConfig"))%>
</c:set>

<meta http-equiv="refresh" content="${refreshTime};">

<title>DWMS LOGIN</title>

<c:set var="cssFile">
	<%="./css/dwms.login."+Utiles.getFieldSetColor()+".css"%>
</c:set>
<style>
<jsp:include page="${cssFile}" flush="true" />
</style>

</head>
<body>
        
<div id="div_container" class="div_container" style="display: none;">
	<div class="div_title">Login</div>
	<form id="realmLogin" method="POST" action="j_security_check" class="login_form">
      <div class="loginIcon"></div>
	  <table class="login_table">
	    <tr>
	      <th align="left">Usuario:</th>
	      <td align="left"><input class="text_field" type="text" name="j_username" id="j_username"></td>
	    </tr>
	    <tr>
	      <th align="left">Contrase&ntilde;a:</th>
	      <td align="left"><input class="text_field" type="password" name="j_password" id="j_password"></td>
	    </tr>
	    <tr>
	      <td align="left"><input class="button login_button" type="submit" value="Log in"><!-- <input class="button login_button" type="submit" value="Log in"> --></td>
	      <td align="right"><input class="button reset_button" type="reset"></td>
	    </tr>
	  </table>
	  	 <%
             String result = request.getParameter("result");
             if(result == null){
                result = "";
             } 
             if (result.equalsIgnoreCase("false")) 
             {
        %>
        <div class="div_error">
        	<span class="span_log_error">Usuario/Contrase&ntilde;a introducidos son incorrectos</span>
        </div>
        <%       
             }
        %>
	</form>

</div>

<div id="div_browser_not_allowed" class="div_ab_container" style="display: none;" >
	<span id="span_browser_not_allowed" class="span_ab"></span>
</div>

<script type="text/javascript">

function getAllowedBrowsers(){
	var jsona = Ext.JSON.decode('${AllowedBrowsers}');
	var text = "El explorador " + Ext.browser.name + " con versi&oacute;n " + Ext.browser.version.version + " no es soportado por la aplicaci&oacute;n.</br>Actualmente, los navegadores soportados son los siguientes:<br/>";
	for (var i = 0; i < jsona.length; i++) {
		text+="• "+jsona[i].show+":";

    	if(jsona[i].exactMode){
    		text+= " versi&oacute;n "+ jsona[i].exact;
    	}else{
    		if(jsona[i].interval.begin != "-1"){
    			text+= " desde la versi&oacute;n "+ jsona[i].interval.begin ;
    		}
    		
    		if(jsona[i].interval.end != "-1"){
    			text+= " hasta la versi&oacute;n "+ jsona[i].interval.end;
    		}
    	}

	    text+= ".</br>";
	}
	return text;
}

function isAllowedBrowser(browserName) {
	if(!${UseAllowedBrowsers})
		return true;
    var jsona = Ext.JSON.decode('${AllowedBrowsers}');
    for (var i = 0; i < jsona.length; i++) {
	    if(jsona[i].browser == browserName){
	    	if(jsona[i].exactMode){
	    		if(jsona[i].exact==Ext.browser.version.version){
	    			return true;
	    		}
	    	}else{
	    		var beginFlag = true;	
	    		var endFlag = true;
	    		
	    		if(jsona[i].interval.begin != "-1" && jsona[i].interval.begin > Ext.browser.version.version){
	    			beginFlag = false;
	    		}
	    		
	    		if(jsona[i].interval.end != "-1" && jsona[i].interval.end < Ext.browser.version.version){
	    			beginFlag = false;
	    		}
	    		
	    		return endFlag && beginFlag;
	    	}
	    }
	}
    return false;
}


if(isAllowedBrowser(Ext.browser.name)){

	<%
	    String uname = request.getParameter("uname");
	    if(uname != null){
	%>
	
	document.getElementById("j_username").value = "${userName}";
	document.getElementById("j_password").value = "<%=Utiles.readConfig("userDefaultPass", "DwmsConfig")%>";
	
	document.forms["realmLogin"].submit();
	<%
		}else{
	%>
	document.getElementById("div_container").style.display = "block";
	<%
		}
	%>
} else{
	document.getElementById("span_browser_not_allowed").innerHTML = getAllowedBrowsers();
	document.getElementById("div_browser_not_allowed").style.display = "block";
}
</script>
</body>
</html>
