/**
 * Funciones comunes que utilizan Promises de Js para el modulo de Oficios
 */


/**
 * Funcion que devuelve el nombre de usuario que esta editando el Oficio
 * 
 * @param idOficio
 * @returns
 */
function getOficioEditingUserName(idOficio){
	return new Ext.Promise(function(resolve, reject) {
		 Ext.Ajax.request({
	            url: 'GetOficioEditingUser',
	            method: 'POST',
	            params: {
	            	oficio_id: idOficio,
	            	userName: fc.globalVariables.connectedUser
	            },
	            success: function(response) {
	            	var editingUserName = "";
	                var json = doJSON(response.responseText);

	                if (json.success) {
	                	editingUserName = getParametro(json.parametros, "editingUserName");
	                	resolve(editingUserName);
	                } else {
	                    var errorMsg = 'Se ha producido un error al comprobar si un usuario se encuentra editando el Oficio';
	                    reject(errorMsg);
	                }
	            },
	            failure: function() {
	                reject('Se ha producido un error en la llamada al servlet GetOficioEditingUser');
	            },
	        });
	});
}


/**
 * Funcion que actualiza el usuario que se encuentra actualizando el Oficio
 * 
 * @param idOficio
 * @returns
 */
function updateOficioEditingUserName(idOficio){
	return new Ext.Promise(function(resolve, reject) {
		 Ext.Ajax.request({
	            url: 'UpdateOficioEditingUser',
	            method: 'POST',
	            params: {
	            	oficio_id: idOficio,
	            	userName: fc.globalVariables.connectedUser
	            },
	            success: function(response) {
	                var json = doJSON(response.responseText);

	                if (json.success) {
	                	var correctMsg = "Se ha actualizado con éxito el usuario que se encuentra editando el Oficio " + idOficio + " a " + fc.globalVariables.connectedUser;              	
	                	resolve(correctMsg);
	                } else {
	                    var errorMsg = 'Se ha producido un error al actualizar el usuario que se encuentra modificando el Oficio';
	                    reject(errorMsg);
	                }
	            },
	            failure: function() {
	                reject('Se ha producido un error en la llamada al servlet UpdateOficioEditingUser');
	            },
	        });
	});
}