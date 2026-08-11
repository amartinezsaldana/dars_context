//Función utilizada para llamar al objeto de audición
//hi1.saveAudit = function (audit_action_id,hi1_request_id, cancel_request_id, get_status_request_id, warrant_procedure_number){
//	Ext.Ajax.request({
//			url : "SaveAuditHi1" ,
//			method: 'POST',
//			params: {
//				'ACTION_ID': audit_action_id,
//	    		'HI1_REQUEST_ID': hi1_request_id,
//	    		'CANCEL_REQUEST_ID': cancel_request_id,
//	    		'GET_STATUS_REQUEST_ID': get_status_request_id,
//	    		'WARRANT_PROCEDURE_NUMBER': warrant_procedure_number
//			},
//        	success: function (result,request)
//    		{
//    		  var json = doJSON(result.responseText);
//    		  if(json.success && result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") == null)
//    		  {
//    			  Ext.Ajax.request({
//						url : 'WriteLog?error_info=info&mensaje=Auditoria guardada correctamente&audit=true',
//						method: 'POST'
//					});  
//    		  }
//    		  else if(result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") != null)
//			  {
//				showSessionExpiredWindow();
//			  }
//    		  else
//    		  {
//					var msg = getParametro(json.parametros, 'msg').valor;
//					Ext.create('hi1.errorMessage').show('ERROR', msg);
//					Ext.Ajax.request({
//						url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet SaveAuditHi1&audit=true',
//						method: 'POST'
//					}); 
//    		  }
//    	 	},
//    	 	failure: function (result,request)
//    		{
//    	 		Ext.create('hi1.errorMessage').show('Error HI1', 'No se ha podido guardar la auditor&iacute;a');
//    	 		Ext.Ajax.request({
//					url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet SaveAuditHi1&audit=true',
//					method: 'POST'
//				});  
//    		}
//	});
//}