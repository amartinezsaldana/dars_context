//Función utilizada para llamar 
//rdhi.saveAudit = function (audit_action_id,sent_request_id, cancel_request_id, get_status_request_id, warrant_procedure_number){
//	Ext.Ajax.request({
//			url : "SaveAudit" ,
//			method: 'POST',
//			params: {
//				'ACTION_ID': audit_action_id,
//	    		'SENT_REQUEST_ID': sent_request_id,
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
//					Ext.create('front.errorMessage').show('ERROR', msg);
//					Ext.Ajax.request({
//						url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet SaveAudit&audit=true',
//						method: 'POST'
//					}); 
//    		  }
//    	 	},
//    	 	failure: function (result,request)
//    		{
//    	 		Ext.create('front.errorMessage').show('Error RDHI', 'No se ha podido guardar la auditor&iacute;a');
//    	 		Ext.Ajax.request({
//					url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet SaveAudit&audit=true',
//					method: 'POST'
//				});  
//    		}
//	});
//}