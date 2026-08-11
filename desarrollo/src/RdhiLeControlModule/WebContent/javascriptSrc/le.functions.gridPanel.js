/**
 * funcion que descarga la evidencia legal seleccionada
 * @param lePkId
 */
function downloadLe(grid){
	processFailed=false;
	Ext.Ajax.request({
		url : '/RdhiLeControlModule/CheckIfContainsMultipleDvd',
		method: 'POST',
		params: {
    		'LE_PK_ID' : grid.getSelection()[0].data.LE_PK_ID,
		},
		timeout: 90000,
		success: function (result,request)
    		{
        },
        failure: function(form, action) { 
        	processFailed=true;
        },
        callback: function(Opts,success, response){
        	if(processFailed == false){
	        	var json = doJSON(response.responseText);
	        	if(json.success){
	        		var param = getParametro(json.parametros, "containsMultipleDvd").valor;
					if(param === 'true'){
						var windInfo = createWindowInfo('Info', 'Esta evidencia Legal tiene m&aacute;s de un dvd.<br> Contacte con un administrador para descargarla ' , grid.id, front.globalVariables.INFO);
						windInfo.show();

					}else{
						try {
							Ext.destroy(Ext.get('Le.download.Iframe'));
						}
						catch(e) {}
						//FIXME A�ADIR COMPROBACION ANTES DE DESCARGAR EL FICHERO
						Ext.DomHelper.append(document.body, {
							tag: 'iframe',
							id:'Le.download.Iframe',
							frameBorder: 0,
							width: 0,
							height: 0,
							css: 'display:none;visibility:hidden;height:0px;',
							src: '/RdhiLeControlModule/DownloadLegalEvidence?LE_PK_ID=' + grid.getSelection()[0].data.LE_PK_ID
						});
//						Ext.Ajax.request({
//							 url : '/DpControlModule/GetServerTime',
//							 method: 'POST',
//							 success: function (result,request){
//								 var json = doJSON(result.responseText);
//								 if (json.success){
//									//insertamos en la auditor�a la descarga
									 front.AuditLegalEvidence(front.audit.actions.LEModule.download, le.globalVariables.userCod, grid.getSelection()[0].data.LE_REFERENCE_NUMBER, le.globalVariables.codGrupo);
// 
//								 }
//							 }
//						});
						
						
						
					}
	        	}
        	}
        	
        	
        }
    });
	

}
/**
 * funcion que comprueba si la evidencia legal se puede descargar
 * @param grid
 */
function checkIfLeIsDownloable(grid){
	var processFailed = false;
	Ext.Ajax.request({
		url : '/RdhiLeControlModule/CheckIfLeIsDownloable',
		method: 'POST',
		params: {
    		'LE_PK_ID' : grid.getSelection()[0].data.LE_PK_ID,
		},
		timeout: 90000,
		success: function (result,request)
    		{
        },
        failure: function(form, action) { 
        	processFailed=true;
        },
        callback: function(Opts,success, response){
        	if(processFailed == false){
	        	var json = doJSON(response.responseText);
	        	if(json.success){
	        		var param = getParametro(json.parametros, "isDownloable").valor;
					if(param === 'true'){
						//si es descargable habilitamos el boton de descarga
						grid.down('component[itemId/="leDownloadButton"]').enable();
					}else{
						grid.down('component[itemId/="leDownloadButton"]').disable();
					}
	        	}
        	}
        	
        	
        }
    });
}