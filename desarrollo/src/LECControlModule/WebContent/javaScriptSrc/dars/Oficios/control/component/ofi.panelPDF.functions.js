/**
 * Funciones relacionadas con el panel PDF del Oficio
 */


/**
 * Funcion que carga el Iframe con el PDF del Oficio
 * 
 * @param rutaPDF
 * @returns
 */
function getPDFIframe(rutaPDF){

	var component = { 
			id: Ext.id(),
			xtype: 'component',
			anchor: '100%, 100%',
			itemId: 'iframeComp',
			name: 'iframeComp',
			autoEl: {
				tag: 'iframe',
				src: '/LECControlModule/LoadPDFContent?ruta_PDF='+rutaPDF
			}					
	};
	return component;
}


/**
 * Funcion que comprueba el contenido del PDF del Oficio y devuelve su ruta
 * 
 * @param oficioId
 * @returns
 */
function checkPDFContent(oficioId){
	return new Ext.Promise(function(resolve, reject){
		Ext.Ajax.request({
			url : 'CheckPDFContentFile',
			method: 'POST',
			params: 
			{ 
				oficio_id: oficioId
			},
			success: function (result,request){  
				var json = doJSON(result.responseText);
				if(json.success){
					var rutaPDF = getParametro(json.parametros, "rutaPDF").valor;  
					resolve(rutaPDF);
					
				}else{
					reject();
				}
			},
			failure: function (result, request){
				reject();
			}
		});
	});
}