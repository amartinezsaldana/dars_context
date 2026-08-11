/**
 * Funcion para recuperar los datos del mandamiento necesarios para generar la auditoria
 */
function callAuditWarrant(warrantPkId, auditActionCode){
	Ext.Ajax.request({
		url: "/FrontDAPI/LoadWarrantDataToAudit",
		//Pasamos como parametro el PkId del mandamiento seleccionado
		method: 'POST',
		params: {
			warrant_pk_id: warrantPkId
			},
			success: function (result,request)
			{
				var json = doJSON(result.responseText);
				if (json.success){
					var warrantIdXml = getParametro(json.parametros, 'warrant_id_xml').valor;
//					Ext.Ajax.request({
//						 url : '/DpControlModule/GetServerTime',
//						 method: 'POST',
//						 success: function (result,request){
//							 var json = doJSON(result.responseText);
//							 if (json.success){
								front.AuditWarrant(auditActionCode, front.globalVariables.connectedUserName, warrantIdXml, front.globalVariables.codGrupo);
//							 }
//						 }
//					});
				}
			}
		});
}

/**
 * Funcion para recuperar los datos del mandamiento necesarios para generar la auditoria
 */
function callAuditWarrantCopy(warrantPkId, auditActionCode, original_warrant_id_xml){
	Ext.Ajax.request({
		url: "/FrontDAPI/LoadWarrantDataToAudit",
		//Pasamos como parametro el PkId del mandamiento seleccionado
		method: 'POST',
		params: {
			warrant_pk_id: warrantPkId
			},
			success: function (result,request)
			{
				var json = doJSON(result.responseText);
				if (json.success){
					var warrantIdXml = getParametro(json.parametros, 'warrant_id_xml').valor;
//					Ext.Ajax.request({
//						 url : '/DpControlModule/GetServerTime',
//						 method: 'POST',
//						 success: function (result,request){
//							 var json = doJSON(result.responseText);
//							 if (json.success){
								front.AuditWarrantCopy(auditActionCode, front.globalVariables.connectedUserName, warrantIdXml, front.globalVariables.codGrupo,original_warrant_id_xml);
//							 }
//						 }
//					});
				}
			}
		});
}


/**
 * Funcion para recuperar los datos de la peticion CD necesarios para generar la auditoria
 */
function callAuditCDModule(sentReqPkId, auditActionCode){
	Ext.Ajax.request({
		url: "/FrontDAPI/LoadCDReqDataToAudit",
		//Pasamos como parametro el PkId de la peticion seleccionada
		method: 'POST',
		params: {
			sentReq_pk_id: sentReqPkId
			},
			success: function (result,request)
			{
				var json = doJSON(result.responseText);
				if (json.success){
					var requestNumber = getParametro(json.parametros, 'request_number').valor;
//					Ext.Ajax.request({
//						 url : '/DpControlModule/GetServerTime',
//						 method: 'POST',
//						 success: function (result,request){
//							 var json = doJSON(result.responseText);
//							 if (json.success){
								front.AuditDataRetention(auditActionCode, front.globalVariables.connectedUserName, requestNumber, front.globalVariables.codGrupo);
//							 }
//						 }
//					});
					
				}
			}
		});
}

/**
 * Funcion para recuperar los datos de la peticion ILC necesarios para generar la auditoria
 */
function callAuditILCModule(hi1PkId, auditActionCode){
	Ext.Ajax.request({
		url: "/FrontDAPI/LoadHI1ReqDataToAudit",
		//Pasamos como parametro el PkId de la peticion seleccionada
		method: 'POST',
		params: {
			hi1_pk_id: hi1PkId
			},
			success: function (result,request)
			{
				var json = doJSON(result.responseText);
				if (json.success){
					var requestNumber = getParametro(json.parametros, 'hi1_request_number').valor;
//					 Ext.Ajax.request({
//						 url : '/DpControlModule/GetServerTime',
//						 method: 'POST',
//						 success: function (result,request){
//							 var json = doJSON(result.responseText);
//							 if (json.success){
								front.AuditLIntervention(auditActionCode, front.globalVariables.connectedUserName, requestNumber, front.globalVariables.codGrupo);
//							 }
//						 }
//					});
				}
			}
		});
}

/**
 * Funcion para recuperar los datos de la peticion ILC necesarios para generar la auditoria
 */
function callAuditILCModuleCopy(original_li_req_id ,hi1PkId, auditActionCode){
	Ext.Ajax.request({
		url: "/FrontDAPI/LoadHI1ReqDataToAudit",
		//Pasamos como parametro el PkId de la peticion seleccionada
		method: 'POST',
		params: {
			hi1_pk_id: hi1PkId
			},
			success: function (result,request)
			{
				var json = doJSON(result.responseText);
				if (json.success){
					var requestNumber = getParametro(json.parametros, 'hi1_request_number').valor;
//					 Ext.Ajax.request({
//						 url : '/DpControlModule/GetServerTime',
//						 method: 'POST',
//						 success: function (result,request){
//							 var json = doJSON(result.responseText);
//							 if (json.success){
								front.AuditLInterventionCopy(auditActionCode, front.globalVariables.connectedUserName, requestNumber, front.globalVariables.codGrupo, original_li_req_id);
//							 }
//						 }
//					});
				}
			}
		});
}