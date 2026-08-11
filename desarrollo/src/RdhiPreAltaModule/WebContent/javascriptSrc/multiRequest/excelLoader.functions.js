/**
 * 
 */
/**
 * Funcion para generar las peticiones de preAlta a partir del excel 
 * @param form
 * @returns
 */
function generateRequestFromExcel(form){

	return new Promise(function (resolve, reject) {
		form.submit({
			url : '/RdhiPreAltaModule/ExcelRequestQeue',
//			params: {
//				h_node_id: front.globalVariables.adHierarchyNodeId
//			},
			success: function(succesForm, action) {
				var json = JSON.parse(action.response.responseText);

				if (json.success) {
					if(json.parametros[0] && json.parametros[0].valor == "error"){
						reject("El fichero Excel no es v&aacute;lido");
					}else{
						callWritelogInfo(front.modules.pre_alta_module, 'Fichero Excel procesado con exito', false);
						resolve("El fichero Excel se ha procesado con éxito");
					}
				}else{
					if(json.validationError && json.validationError.localCompare("error")){
						reject("El fichero Excel no es v&aacute;lido");
					}
				}
			},
			failure: function(form, action) {
				callWritelogError(front.modules.pre_alta_module, 'Se ha producido un error en la llamada al servlet ExcelRequestQeue', false);
				reject("Se ha producido un error al intentar procesar el fichero Excel");
			},
		});
	});
}