/**
 * Funciones de LECRIM
 */


/**
 * Funcion que genera el PDF del Oficio
 * 
 * @param oficioId
 * @returns
 */
function generatePdfOficio(oficioId){
	return new Ext.Promise(function(resolve, reject){
		Ext.Ajax.request({
			url: 'GeneratePDFOficio',
			method: 'POST',
			params: {
				oficio_id: oficioId
			},
			success: function(response) {
				var json = doJSON(response.responseText);
				
				if (json.success) {
					resolve();
				} else {
					var errorMsg = 'Se ha producido un error al generar el PDF para el Oficio ' + oficioId;
					reject(errorMsg);
				}
			},
			failure: function() {
				reject('Se ha producido un error en la llamada al servlet GeneratePDFOficio');
			},
		});
	});
}