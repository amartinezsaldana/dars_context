/**
 * Funcion general para la visualizacion de los datos de Mandamientos Judiciales
 * y peticiones asociadas a ellas
 * @param record
 * @param gridId
 * @returns
 */

function getWarrantDataPanel(row, gridId, windowId, fpId){
	warrantDataFormPanel = Ext.create('front.warrantFormPanel',{
		id: fpId + '_warrantFormPanel',
		region: 'north',
		height: '33%',
		itemId: 'container_attr_panel',
		attributes: {
			/*Atributo que utilizamos para indicar el modo del formulario de mandamiento,
			* se usara para comprobaciones en el combo de sistema de monitorizacion en DGP*/
			formMode: front.globalVariables.formModeView,
			fpId: fpId,
			module: front.auditVariables.WARRANT_MODULE
		},
		//Pasamos el id del grid como atributo para poder manipular componentes con ids dinamicos.
		 /**
		  * Propiedad del formulario utilizada para que al comprobar si han cambiado campos con 
		  * la funcion form.isDirty() o se haga un form.reset(), se usen los originalValues fijados
		  * de cada campo en lugar de los valores iniciales al crear el formulario por primera vez.
		  **/
		 trackResetOnLoad : true,
		 listeners: {
			  beforeRender: function(myForm, eOpts){				 
				 
				Ext.getCmp(fpId + '_idComboTowns').setDisabled(false);
				Ext.getCmp(fpId + '_idComboCourts').setDisabled(false);
				Ext.getCmp(fpId + '_warrantHiddenId').setValue(row.get('WARRANT_PK_ID'));
				/*Comprueba el estado de las peticiones*/
		    	Ext.Ajax.request({
		    		url : "CheckPetitionsState" ,
		    		method: 'POST',
		    		params: {
		    			warrantPkId: row.get('WARRANT_PK_ID'),
		    			canConfirmPetitionCD: ad.actionVariables.MJConfirmarPetCd,
		    			canConfirmPetitionILC: ad.actionVariables.MJConfirmarPetIlc
		    	    },
		    		success: function(response){			
		    			var json = doJSON(response.responseText);			
		    			if(json.success){
		    				var num = getParametro(json.parametros, "numPetitions").valor;
		    				if (num != 0){
		    					Ext.getCmp(fpId + '_editButtonId').setHidden(true);
		    					/*Para borrar el peque�o toolbar que aparece debajo del formulario del Mandamiento Judicial
		    					 * correspondiente al boton de Editar*/
		    					var warrantForm = Ext.getCmp(fpId+'_warrantFormPanel');
		    					warrantForm.dockedItems.getAt(0).hide();
		    				} 
		    			}else{
		    				Ext.getCmp(fpId + '_editButtonId').setHidden(true);
		    				Ext.Ajax.request({
			    				url : 'WriteLog?error_info=error&mensaje=ERROR al comprobar el estado de las peticiones.',
			    				method: 'POST'
			    			}); 
		    			}
		    		},
		    		failure: function (response){	
		    			Ext.Ajax.request({
		    				url : 'WriteLog?error_info=error&mensaje=ERROR al comprobar el estado de las peticiones.',
		    				method: 'POST'
		    			}); 	
		    		},
		    		callback: function() {
		    			
		    			//Cargamos los datos del Mandamiento Judicial
						  Ext.Ajax.request({
								url : "LoadWarrantData" ,
								method: 'POST',
								params: {
									warrantPkId: row.get('WARRANT_PK_ID')						
							    },
							    success: function (result, request) {
							    	
							    	var json = doJSON(result.responseText);
							    	var keys = [];
									for(var key in json){
										keys.push(key);
									}

									for(keyPosition in keys){
										var value = json[keys[keyPosition]];
										if (row.data[keys[keyPosition]] == undefined){
											row.data[keys[keyPosition]]=value;
										}
									}
							    	showOriginalWarrantLabel(fpId, row.get("ORIGINAL_WARRANT_DATE"), fpId);
									
									disableWarrant(fpId);
							    	
									//TODO, cargar tambien el ID del adjunto del mandamiento
									//console.log('valor del adjunto del mandamiento warrant.dataForm: '+ json.WARRANT_ATTACHMENT_ID);
							    	loadWarrant(fpId, row.get('WARRANT_PK_ID'), json.COURT_ID, row.get('PROCEDURE_NUMBER'), 
							    			json.PROCEDURE_TYPE_ID, json.CSP_ID, row.get('WARRANT_DOCUMENT_DATE'), json.WARRANT_FILENAME, json.WARRANT_ID_XML,json.COD_GRUPO, json.NUM_REF_INTERNA,
							    			json.WARRANT_ATTACHMENT_ID);
							    	
							    	Ext.getCmp(fpId + '_warrantAttachmentId').setValue(json.WARRANT_ATTACHMENT_ID);
							    	Ext.getCmp(fpId + '_idDiligPrevHidden').setValue(json.DILIG_PREV_ID);
		
							    }					    
						  });
		    			
		    		}
		    	});

						  
			  }
		 }
	});
	
	return warrantDataFormPanel;
}