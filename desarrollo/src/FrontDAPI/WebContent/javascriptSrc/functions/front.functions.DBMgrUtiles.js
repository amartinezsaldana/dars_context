
/**
 * Funcion para desbloquear una peticion
 * @param pkId
 * @param ModuleId
 * @param msg
 */
function releaseLockEditUser(pkId, ModuleId, msg){
    
    Ext.Ajax.request({
		url : '/FrontDAPI/ReleaseLockEditUser', 
		method: 'POST',
		params: {
			'pkId': pkId,
			'module_id': ModuleId,
    		'connected_user': front.globalVariables.userName
		},
		timeout: 90000,
		success: function (result,request)
    		{
        	var json = JSON.parse(result.responseText);
        	
        	if(json.success)
			{
        		callWritelogInfo(front.modules.front_dapi, '-- editing_user desbloqueado correctamente ' + msg + pkId, false);
    		}else{
    			callWritelogError(front.modules.front_dapi, '-- Error al desbloquear editing_user ' + msg + pkId, false);
    		}
        },
        failure: function(form, action) {
        	callWritelogError(front.modules.front_dapi, '-- Error en la llamada al servlet ReleaseLockEditUser '+ msg + pkId, false);
        }
	});
}

/** 
* Funcion para devolver el estado anterior a una petición que no se ha modificado
**/
function rollbackHiState(pkId, moduleId){
	
		Ext.Ajax.request({
			url : "/RdhiControlModule/UpdateHiStatesFromRollback" ,
			method: 'POST',
			params: {
				pk_Id: pkId,
				module_Id: moduleId
		    },
		    timeout: 90000,
			success: function(response){
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=INFO estado actualizado',
					method: 'POST'
				}); 
			},
			failure: function (response){
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR al actualizar el estado de la peticion&audit=false',
					method: 'POST'
				});  
			}
	
		});
	
}