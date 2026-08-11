/**
 * Funcion que filtra el combo de Localidades al seleccionar una Provincia en la Info de Juzgado
 */
function onProvinceSelect(obj,fpId) {
	
    var town = Ext.getCmp(fpId+'_idComboTowns');
    var court = Ext.getCmp(fpId+'_idComboCourts');
    
    town.getStore().load({
        params: {'province_code': obj.getValue(),
        		 'has_court': true	
        		}
    });
    
    town.enable();
    town.clearValue();
    town.clearInvalid();
    town.store.clearFilter(false); //limpiamos el filtro de busqueda del combo
    
    court.disable();
    court.store.clearFilter(false); //limpiamos el filtro de busqueda del combo
   
}
/**
 * Funcion que filtra el combo de Localidades al seleccionar una Provincia en la Info de Juzgado
 * usando itemDown
 */
function onProvinceSelectItemDown(obj) {
	
	var provincies = obj.down('component[itemId/="panel.warrant.combo.provincies"]');
    var town = obj.down('component[itemId/="panel.warrant.combo.towns"]');
    var court = obj.down('component[itemId/="front.panel.warrant.combo.courts"]');
    
    town.getStore().load({
        params: {'province_code': provincies.getValue(),
        		 'has_court': true	
        		}
    });
    
    town.enable();
    town.clearValue();
    town.clearInvalid();
    town.store.clearFilter(false); //limpiamos el filtro de busqueda del combo
    
    court.disable();
    court.store.clearFilter(false); //limpiamos el filtro de busqueda del combo
   
}

/**
 * Funcion que filtra el combo de Localidades al seleccionar una Provincia en la Info de Juzgado
 */
function onTownSelect(obj,fpId) {
	
    var court = Ext.getCmp(fpId+'_idComboCourts');
    
    court.getStore().load({
        params: {'town_id': obj.getValue()}
    });
    
    court.enable();
    court.clearValue();
    court.clearInvalid();
    court.store.clearFilter(false); //limpiamos el filtro de busqueda del combo
   
}
/**
 * Funcion que filtra el combo de Localidades al seleccionar una Provincia en la Info de Juzgado
 */
function onTownSelectItemDown(obj) {
	
	var town = obj.down('component[itemId/="panel.warrant.combo.towns"]');
    var court = obj.down('component[itemId/="front.panel.warrant.combo.courts"]');
    
    court.getStore().load({
        params: {'town_id': town.getValue()}
    });
    
    court.enable();
    court.clearValue();
    court.clearInvalid();
    court.store.clearFilter(false); //limpiamos el filtro de busqueda del combo
   
}

/** 
 * Funcion que convierte el valor de la propiedad del fichero de configuracion 
 * pasado como parametro al correspondiente booleano
 **/
function convertStringToBoolean(propertyString){
	//Comparamos el valor que tiene la propiedad si es 'true', booleanProperty ser� true, en cualquier otro caso ser� false.
	var booleanProperty = (propertyString.toLowerCase() === 'true');
	return booleanProperty;
}

/**
 * Funcion que carga el fichero seleccionado en Warrant File
 */
function loadWarrantFileWarrantForm(fpId){
    Ext.getCmp(fpId+'_warrantFile').clearOnSubmit = false; //Por si venimos de un envio previo de otra solicitud
    var form = Ext.getCmp(fpId+'_formWarrantAttachment').getForm();
    if(form.isValid()){
        form.submit({
            url: '/FrontDAPI/GetFileContentWarrantAttachment',
            waitMsg: 'Cargando Fichero...',
            success: function(form, action) 
            {				                          
              var json = action.result;
              var filename = getParametro(json.parametros,'warrantFileName').valor;
              var warrantAttachmentId = getParametro(json.parametros,'warrantAttachmentId').valor;
              var warrantAttachmentPath = getParametro(json.parametros,'warrantAttachmentFilePath').valor;
              
			  if(json.success)
			  {											  
				  Ext.getCmp(fpId+'_warrantAttachmentId').setValue(warrantAttachmentId);
				  //Refrescaremos la visualizaci�n de PDF.
                  if(Ext.getCmp(fpId + '_PDF_panel') != null){
                  	reloadPDFPanel(fpId , warrantAttachmentPath);
                  }
				  Ext.Ajax.request({
						url : 'WriteLog?error_info=info&mensaje=Archivo '+filename+' guardado en base de datos&audit=false',
						method: 'POST'
					});  
				  
				  front.Message.slideInfo('INFO','Archivo '+filename+' cargado satisfactoriamente');
				  Ext.getCmp(fpId+'_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento  </b><img src=images/tick.png>');
			  }
			  else
			  {
					Ext.getCmp(fpId+'_warrantFile').setRawValue("");
					var title = 'ERROR';
		            var json = action.result;
			 		var msgError = getParametro(json.parametros, 'msg').valor;
			 		var windError = createWindowInfo(title, msgError , fpId, front.globalVariables.ERROR);
			 		windError.show();
			 		
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet GetFileContentWarrantAttachment&audit=false',
						method: 'POST'
					}); 
			  }
            },
            failure: function(form, action)  
            {                
            	var title = 'ERROR';
            	var json = action.result;
		 		var msgError = getParametro(json.parametros, 'msg').valor;
				var windError = createWindowInfo(title, msgError , fpId, front.globalVariables.ERROR);
				windError.show();
                Ext.getCmp(fpId+'_warrantFile').setRawValue("");
            }
        });
        }
}

/**
 * Funcion que carga el fichero seleccionado en Warrant File
 */
function loadWarrantFileWarrantFormItemDown(warrant_panel, pdfPanel){
	
	pdfPanel = warrant_panel.up().up().down('component[itemId/="PDF.panel"]');
	var warrantFile = warrant_panel.down('component[itemId/="front.panel.warrant.form.warrantFileForm.field.warrantFileName"]');
	warrantFile.clearOnSubmit = false; //Por si venimos de un envio previo de otra solicitud
    var formW = warrant_panel.down('component[itemId/="WARRANT_FILE_FORM"]').getForm();
    wp2 = warrant_panel.up('component[itemId/="warrantWindow"]');
    if(formW.isValid()){
        formW.submit({
        	
            url: '/FrontDAPI/GetFileContentWarrantAttachment',
            waitMsg: 'Cargando Fichero...',
            success: function(form, action) 
            {		
            	
              var json = action.result;
              
              
			  if(json.success)
			  {			
				  var filename = getParametro(json.parametros,'warrantFileName').valor;
	              var warrantAttachmentId = getParametro(json.parametros,'warrantAttachmentId').valor;
	              var warrantAttachmentPath = getParametro(json.parametros,'warrantAttachmentFilePath').valor;
				  warrant_panel.down('component[itemId/="front.panel.warrant.combo.warrantAttachmentId"]').setValue(warrantAttachmentId);
				  //Refrescaremos la visualizaci�n de PDF.
                  if(pdfPanel != null){
                	  reloadPDFPanelItemDown(pdfPanel , warrantAttachmentPath);
                	  
                  }
				  Ext.Ajax.request({
						url : 'WriteLog?error_info=info&mensaje=Archivo '+filename+' guardado en base de datos&audit=false',
						method: 'POST'
					});  
				  
				  front.Message.slideInfo('INFO','Archivo '+filename+' cargado satisfactoriamente');
				  warrant_panel.down('component[itemId/="WARRANT_FILE_CONTAINER"]').setFieldLabel(front.multilanguage.frontDAPI.warrantForm.warrantAttachment[front.language]+' <img src=images/tick.png>');
			  }
			  else
			  {
				  	warrantFile.setRawValue("");
					var title = 'ERROR';
		            var json = action.result;
		            var windError = createWindowInfo(title, msgError , wp2.id, front.globalVariables.ERROR);
		            windError.show();
			 		
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet GetFileContentWarrantAttachment&audit=false',
						method: 'POST'
					}); 
			  }
            },
            failure: function(form, action)  
            {
            	var title = 'ERROR';
            	var json = action.result;
		 		var msgError = getParametro(json.parametros, 'msg').valor;
		 		var windError = createWindowInfo(title, msgError , wp2.id, front.globalVariables.ERROR);
		 		windError.show();
			 	warrantFile.setRawValue("");
            }
        });
        }
}

///*0002901: REQ-0009 (C.D.): Copiar Peticiones a partir de una dada
//  * Se deja en espera este ticket que ser� necesario continuar m�s adelante*/
///**
// * Funcion para cargar el archivo del mandamiento de la copia de peticiones a partir de un mandamiento.
// */
//function loadWarrantFile(window, dynamicId){
//	
//	var form = window.down('component[itemId/="warrant.file.form"]');
//	var pdfPanel =window.down('component[id/="_PDF_panel"]');
//
//	form.submit({
//		url: '/FrontDAPI/GetFileContentWarrantAttachment',
//		waitMsg: 'Cargando Fichero...',
//		success: function(form, action) 
//		{				                          
//			var json = action.result;
//			var filename = getParametro(json.parametros,'warrantFileName').valor;
//			var warrantAttachmentId = getParametro(json.parametros,'warrantAttachmentId').valor;
//			var warrantAttachmentPath = getParametro(json.parametros,'warrantAttachmentFilePath').valor;
//
//			if(json.success)
//			{
//				window.down('component[id/="_warrantAttachmentId"]').setValue(warrantAttachmentId);
//				//Refrescaremos la visualizaci�n de PDF.
//				if(pdfPanel != null){
//					reloadPDFPanel(dynamicId , warrantAttachmentPath);
//				}
//
//				callWritelogError(front.modules.cd_module, '-- Archivo '+filename+' guardado en base de datos', false);
//				front.Message.slideInfo('INFO','Archivo '+filename+' cargado satisfactoriamente');				
//			}
//			else
//			{
//				window.down('component[itemId/="warrant.fileField"]').setRawValue("");
//				var title = 'ERROR';
//				var json = action.result;
//				var msgError = getParametro(json.parametros, 'msg').valor;
//				var windError = createWindowInfo(title, msgError , window.id, "Error");
//				windError.show();
//
//				callWritelogError(front.modules.cd_module, '-- Success False en la llamada al Servlet GetFileContentWarrantAttachment', false);
//			}
//		},
//		failure: function(form, action)  
//		{    
//			window.down('component[itemId/="warrant.fileField"]').setRawValue("");
//			var title = 'ERROR';
//			var json = action.result;
//			var msgError = getParametro(json.parametros, 'msg').valor;
//			var windError = createWindowInfo(title, msgError , window.id, "Error");
//			windError.show();
//
//			callWritelogError(front.modules.sgi_module, '-- Error al crear una incidencia (llamada servlet SaveNewInc)', false);
//		}
//	});
//}


/**
 * Funcion para deshabilitar el boton de visualizar archivo
 * @param fpId
 * @param event
 */
function disableDownloadWarrantAttachment(fpId,event){
	Ext.getCmp(fpId+'_visualizeWarrantFileButtonId').setDisabled(event);
}


function clearWarrant(){
	
}


function newWarrant(){

}


function loadWarrant(fpId, warrantPkId, courtId, procedureNumber, procedureTypeId, cspId, warrantCreationDate, warrantFilename, warrantIdXml, codGrupo, numRefInterna, warrantAttachId){
	
	initCourtCombos(courtId, warrantPkId, fpId);
	/*Objeto para almacenar todas las variables que sean necesarias para la carga inicial de los stores de los combos*/
	var data = {cspId: cspId};
	var comboCsp = Ext.getCmp(fpId+'_idComboCSPWarrant');
	var comboLeas = Ext.getCmp(fpId+'_idComboLeasWarrant');
	/*Inicializamos los stores de los combos necesarios*/
	loadStoresWarrant(comboCsp, comboLeas, data);
	//loadStoresWarrant(comboCsp, comboLeas, data, warrantIdXml);
	
	Ext.getCmp(fpId+'_ProcedureNumber').setValue(procedureNumber);
	Ext.getCmp(fpId+'_idComboProcedureTypes').setValue(procedureTypeId);
	
	var parts = warrantIdXml.split("_");
	comboLeas.setValue(parts[0]);

	Ext.getCmp(fpId+'_warrantDocumentDate').setValue(warrantCreationDate);
	Ext.getCmp(fpId+'_warrantFile').setRawValue(warrantFilename);
	
	// 0002745: PFN: No se trata error al introducir un n�mero de referencia interna duplicado.
	if(numRefInterna!=null && numRefInterna!=undefined){
		Ext.getCmp(fpId+'_numRefInternaId').setValue(numRefInterna);
	}
	
	//console.log('asignamos el warrantAttId: '+ warrantAttachId)
	Ext.getCmp(fpId + '_warrantAttachmentId').setValue(warrantAttachId);
	
	Ext.getCmp(fpId + '_idComboUserGroupsWarrant').getStore().load({
		params:{
			codGrupo: codGrupo
		},
		callback : function(records, options, success) {
	        	Ext.getCmp(fpId + '_idComboUserGroupsWarrant').setValue(codGrupo);
	    }
	});
	

}

function disableWarrant(fpId){

	Ext.getCmp(fpId + '_idComboProvinces').setReadOnly(true);
	Ext.getCmp(fpId + '_idComboProvinces').setEditable(false);
	Ext.getCmp(fpId + '_idComboTowns').setReadOnly(true);
	Ext.getCmp(fpId + '_idComboTowns').setEditable(false);
	Ext.getCmp(fpId + '_idComboCourts').setReadOnly(true);
	Ext.getCmp(fpId + '_idComboCourts').setEditable(false);
	Ext.getCmp(fpId + '_ProcedureNumber').setReadOnly(true);
	Ext.getCmp(fpId + '_ProcedureNumber').setEditable(false);
	Ext.getCmp(fpId + '_idComboProcedureTypes').setReadOnly(true);
	Ext.getCmp(fpId + '_idComboProcedureTypes').setEditable(false);
	Ext.getCmp(fpId + '_idComboCSPWarrant').setReadOnly(true);
	Ext.getCmp(fpId + '_idComboCSPWarrant').setEditable(false);
	Ext.getCmp(fpId + '_idComboLeasWarrant').setReadOnly(true);
	Ext.getCmp(fpId + '_idComboLeasWarrant').setEditable(false);
	Ext.getCmp(fpId + '_warrantFile').setEditable(false);
	Ext.getCmp(fpId + '_warrantFile').button.setDisabled(true);
	Ext.getCmp(fpId + '_resetWarrantFileButtonId').setDisabled(true);
	Ext.getCmp(fpId + '_warrantDocumentDate').setReadOnly(true);
	Ext.getCmp(fpId + '_warrantDocumentDate').setEditable(false);
	//0002745: PFN: No se trata error al introducir un n�mero de referencia interna duplicado.
	Ext.getCmp(fpId + '_numRefInternaId').setReadOnly(true);
	Ext.getCmp(fpId + '_numRefInternaId').setEditable(false);
	Ext.getCmp(fpId + '_idComboUserGroupsWarrant').setReadOnly(true);
	Ext.getCmp(fpId + '_idComboUserGroupsWarrant').setEditable(false);
}

function enableWarrant(fpId){
	
	//La Operadora y el Sistema no son editables
	Ext.getCmp(fpId + '_idComboProvinces').setEditable(true);
	Ext.getCmp(fpId + '_idComboProvinces').setReadOnly(false);
	Ext.getCmp(fpId + '_idComboTowns').setEditable(true);
	Ext.getCmp(fpId + '_idComboTowns').setReadOnly(false);
	Ext.getCmp(fpId + '_idComboCourts').setEditable(true);
	Ext.getCmp(fpId + '_idComboCourts').setReadOnly(false);
	Ext.getCmp(fpId + '_ProcedureNumber').setEditable(true);
	Ext.getCmp(fpId + '_ProcedureNumber').setReadOnly(false);
	Ext.getCmp(fpId + '_idComboProcedureTypes').setEditable(true);
	Ext.getCmp(fpId + '_idComboProcedureTypes').setReadOnly(false);
//	Ext.getCmp(fpId + '_idComboCSPWarrant').setEditable(true);
//	Ext.getCmp(fpId + '_idComboCSPWarrant').setReadOnly(false);
//	Ext.getCmp(fpId + '_idComboLeasWarrant').setEditable(true);
//	Ext.getCmp(fpId + '_idComboLeasWarrant').setReadOnly(false);
	Ext.getCmp(fpId + '_warrantFile').setEditable(true);
	Ext.getCmp(fpId + '_warrantFile').button.setDisabled(false);
	Ext.getCmp(fpId + '_resetWarrantFileButtonId').setDisabled(false);
	Ext.getCmp(fpId + '_warrantDocumentDate').setEditable(true);
	Ext.getCmp(fpId + '_warrantDocumentDate').setReadOnly(false);
	//0002745: PFN: No se trata error al introducir un n�mero de referencia interna duplicado.
	Ext.getCmp(fpId + '_numRefInternaId').setEditable(true);
	Ext.getCmp(fpId + '_numRefInternaId').setReadOnly(false);
	Ext.getCmp(fpId + '_idComboUserGroupsWarrant').setReadOnly(false);
	Ext.getCmp(fpId + '_idComboUserGroupsWarrant').setEditable(true);

}

function updateWarrant(id, warrantPkId, warrantWindowId){

	var ventanaGuardado = Ext.MessageBox.wait('Guardando Mandamiento en Base de Datos');
	var courtId = Ext.getCmp(id + '_idComboCourts').getValue();
	var procedureNumber = Ext.getCmp(id + '_ProcedureNumber').getValue();
	var procedureTypeId = Ext.getCmp(id + '_idComboProcedureTypes').getValue();
	var warrantCreationDate = Ext.Date.format(Ext.getCmp(id + '_warrantDocumentDate').value,'d/m/Y');
	var warrantAttachmentId = Ext.getCmp(id + '_warrantAttachmentId').getValue();
	var diligPrevId = Ext.getCmp(id + '_idDiligPrevHidden').getValue();
	var cspId = Ext.getCmp(id + '_idComboCSPWarrant').getValue();
	var numRefInterna = Ext.getCmp(id + '_numRefInternaId').getValue();
	var codGrupo = Ext.getCmp(id + '_idComboUserGroupsWarrant').getValue();
	
	Ext.Ajax.request({
		url: "UpdateWarrant",
		//Pasamos como parametro el id del mandamiento seleccionado
		method: 'POST',
		params: {
	        warrantPkId: warrantPkId,
	        courtId: courtId,
	        cspId: cspId,
	        procedureNumber: procedureNumber,
	        procedureTypeId: procedureTypeId,
	        warrantCreationDate: warrantCreationDate,
	        warrantAttachmentId: warrantAttachmentId,
	        diligPrevId: diligPrevId,
	        numRefInterna: numRefInterna,
	        cod_grupo: codGrupo
//FIXME Este c�digo quedar� pendiente de la confirmaci�n de funcionalidad de la visualizaci�n en la aplicaci�n
			,user_HNode_PkId: front.globalVariables.adHierarchyNodeId
	    },
		success: function (result,request)
		{
        	ventanaGuardado.close();        	
        	var json = doJSON(result.responseText);
           	
        	if(json.success) {
        		//TODO Editar las peticiones de un mandamiento que no se hayan confirmado las peticiones.
        		
        		/*var grid = Ext.getCmp('requestGridHIA'+warrant.globalVariables.formOrGrid);
        		var updatedOk = true;
        		for (var i = 0; i < grid.getStore().data.length; i++) { 
                    var record = grid.getStore().getAt(i); 
                    record.data.SENT_REQUEST_PK_ID
                }*/
        		//TODO Comprobacion cambio de la diligencia previa.
        		
        		updateWarrantEditUser(warrantPkId);
        		var buttonFunction =  function(button, event)
        		{ 
        			Ext.getCmp(warrantWindowId).close();
        		};
        		var title = "INFO";
        		var msg = "Se ha actualizado el Mandamiento Judicial correctamente.";
        		var messageWindow = Ext.create('front.customMessageWindow',{
        			id: id+'_updateWarrant'+'_msgWindow',
        			attributes:{
        				title: title,
        				value: msg,
        				compId: warrantWindowId,
        				windType: 'info',
        				buttFunc: buttonFunction,
        				msgWindowId: id+'_updateWarrant'+'_msgWindow'
        			}
        		});
        		messageWindow.show();

				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=El mandamiento se ha guardado correctamente',
					method: 'POST'
				});
				
				/*Insertamos la accion de auditoria de editar mandamiento*/
				callAuditWarrant(warrantPkId, front.audit.actions.warrantModule.edit);
				
			} else {
				
				var title = 'ERROR';
	    	 	var msgError =  "Se ha generado un error al actualizar el Mandamiento Judicial";
	    	 	var windError = createWindowInfo(title, msgError , warrantWindowId, front.globalVariables.ERROR);
	    	 	windError.show();
		    	 	
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet UpdateWarrant&audit=false',
					method: 'POST'
				});
    		 }
        },
        failure: function(result, request) {	
        	ventanaGuardado.close();
        	
        	var title = 'ERROR';
    	 	var msgError =  "Se ha producido un error al actualizar el Mandamiento Judicial";
    	 	var windError = createWindowInfo(title, msgError , warrantWindowId, front.globalVariables.ERROR);
    	 	windError.show();
        	
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=Error en la llamada al servlet UpdateWarrant',
				method: 'POST'
			});  
                     
        }
		
	});
}


/*Funcion que se encargara de inicializar los combos de provincia, ciudad y juzgado de la ventana
 * Modificar Mandamiento */
function initCourtCombos(courtId, warranPkId, fpId){
	
	Ext.Ajax.request({
		url : '/FrontDAPI/LoadCourtDataCombos',
		method: 'POST',
		params: {
			COURT_ID: courtId   
		},
		success: function (result,request){
		}
		,callback: function(combo, request, response){
			var json = doJSON(response.responseText);
			if(json!=null && json != 'undefined'){
				if(json.success){
					//Recuperamos los datos que necesitamos para inicializar los combos
					var provinceCode = getParametro(json.parametros, "provinceCode").valor;

					/*Como los valores que podemos recuperar del get parametro siempre los recuperaremos com Strings, en caso
					 * de que sea un ID o valor numerico como en el TOWN_ID en el datamodel de towns, sera necesario hacer 
					 * un parseInt de los valores que corresponda */
					var townId = parseInt(getParametro(json.parametros, "townId").valor);
					Ext.getCmp(fpId+'_idComboProvinces').getStore().load();
					Ext.getCmp(fpId+'_idComboProvinces').setValue(provinceCode);

					//Cargamos el combo de ciudades filtrado por provincia.
					onProvinceSelect(Ext.getCmp(fpId+'_idComboProvinces'),fpId);
					Ext.getCmp(fpId+'_idComboTowns').setValue(townId);

					//Cargamos el combo de juzgados filtrado por ciudades
					onTownSelect(Ext.getCmp(fpId+'_idComboTowns'),fpId);
					Ext.getCmp(fpId+'_idComboCourts').setValue(courtId);
				}
			}
		}
	});
}

function onCspSelectWarrant(obj,fpId) {
	
	var service = Ext.getCmp(fpId + '_idComboServices_simpleForm');
	//var serviceBlock = Ext.getCmp(fpId + '_idComboServiceBlocks');
	service.getStore().load({
		params: {
			'csp_id': Ext.getCmp(fpId+'_idComboCSPWarrant').getValue()
		}
	});
  
	//Eliminamos el catalogo de peticiones HIA que teniamos hasta el momento disponible.
	var hiaGrid = Ext.getCmp(fpId+'_HIAgrid');
	if(hiaGrid != 'undefined'){
    	hiaGrid.store.removeAll();
	}
	service.enable();
	service.clearValue();
	service.clearInvalid();
	service.store.clearFilter(false); //limpiamos el filtro de busqueda del combo
  
	//serviceBlock.disable();
	//serviceBlock.clearValue();
	//serviceBlock.clearInvalid();
	//serviceBlock.store.clearFilter(false); //limpiamos el filtro de busqueda del combo
	
	//eliminar el formulario que hubiese
	removeInputFormWarrant(fpId);
}

//Funcion que elimina el formulario que habia, si estaba definido.
//formToAdd contendra el formulario que se esta mostrando
function removeInputFormWarrant(fpId){
	if(Ext.getCmp(fpId).attributes != undefined && Ext.getCmp(fpId).attributes.formToAddId!=''){
		var inputFormToAddId = Ext.getCmp(fpId).attributes.formToAddId;
		if(Ext.getCmp(fpId).attributes.formDateId!=''){
			var formDateId = Ext.getCmp(fpId).attributes.formDateId;
			Ext.getCmp(fpId+'_datosPeticion').remove(Ext.getCmp(formDateId), true);
		}
		Ext.getCmp(fpId+'_datosPeticion').remove(Ext.getCmp(inputFormToAddId));
		Ext.getCmp(fpId+'_datosPeticion').updateLayout();
	}else if(Ext.getCmp(fpId+ '_warrantPetitionsForm') != '' && Ext.getCmp(fpId+ '_warrantPetitionsForm').attributes.formToAddId!=''){
		var inputFormToAddId = Ext.getCmp(fpId+ '_warrantPetitionsForm').attributes.formToAddId;
		if(Ext.getCmp(fpId+ '_warrantPetitionsForm').attributes.formDateId!=''){
			var formDateId = Ext.getCmp(fpId+ '_warrantPetitionsForm').attributes.formDateId;
			Ext.getCmp(fpId+'_datosPeticion').remove(Ext.getCmp(formDateId), true);
		}
		Ext.getCmp(fpId+'_datosPeticion').remove(Ext.getCmp(inputFormToAddId));
		Ext.getCmp(fpId+'_datosPeticion').updateLayout();
	}
}

function warrantFormValidation(fpId){
	
	var form = Ext.getCmp(fpId+'_warrantFormWithoutFile').getForm();
	
	if(Ext.getCmp(fpId + '_sendButtonCd') != null){
		
		if(form.isValid()){
			var grid = Ext.getCmp(fpId + '_peticionCdCatalogue_grid');
			var cantidad = grid.getStore().getCount();
			var selections = grid.getSelectionModel().getSelection();
			if (cantidad > 1 && selections.length == cantidad) {
				//Se ha seleccionado todas las peticiones, por lo que se puede enviar la solicitud.
				Ext.getCmp(fpId + '_sendButtonCd').setDisabled(false);
			}
			else{
				Ext.getCmp(fpId + '_sendButtonCd').setDisabled(true);
			}
		}else{
			Ext.getCmp(fpId + '_sendButtonCd').setDisabled(true);
		}
	}
}

/**
 * Funcion realizar la carga inicial de los stores de los combos pasados como par�metros.
 * @param cspCombo
 * @param comboLeas
 * @param data
 */
function loadStoresWarrant(cspCombo,comboLeas, data){
	
	comboLeas.store.load();
	
	cspCombo.store.load({
		params: {
			'csp_id': data.cspId
		},
		callback: function(){
			//A veces va tan lenta la ejecucion que no da tiempo a que se setee el valor.
			cspCombo.setValue(data.cspId);
		}
	});
}
/**
 * Funcion que carga el LEA_ID del codigo de grupo seleccionado en el combo Grupo
 * @param obj
 * @param fpId
 */
function loadLeaIdByCodGrupoCombo(obj,fpId){
	var comboLea = Ext.getCmp(fpId+'_idComboLeasWarrant');
	
	Ext.Ajax.request({
		url : '/FrontDAPI/GetLeaFromUserGroup',
		method: 'POST',
		params: 
	  	  { 
			cod_grupo: Ext.getCmp(fpId + '_idComboUserGroupsWarrant').getValue()
	  	  },
	  	success: function(response){
			var json = doJSON(response.responseText);
			if(json.success){
				var lea_alias = getParametro(json.parametros, "lea_alias");
				
				/*Si tenemos datos de lea en el directorio activo, los cargamos en el combo y verificamos
				con la configuracion del directorio activo si el usuario tiene permiso para editar o no el combo*/
				if(lea_alias.valor!='' && lea_alias.valor!=null){
					/*Cargamos el combo de leas y le asignamos el valor recuperado del directorio activo*/
					comboLea.store.load({
						callback : function(records, options, success) {
							comboLea.setValue(lea_alias.valor);
						}
					});
				}else{
					comboLea.clearValue();
			
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=ERROR al recuperar el lea_alias del grupo del usuario en el AD&audit=false',
						method: 'POST'
					});
				}
				
			}else{
				comboLea.clearValue();
			
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR al recuperar el lea_alias del grupo del usuario en el AD&audit=false',
					method: 'POST'
				});
			}

		},
		failure: function (response){	
			comboLea.clearValue();
					        			
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR al recuperar el lea_alias del grupo del usuario en el AD&audit=false',
				method: 'POST'
			});
		}
	});
}

/**
 * Funcion que carga el LEA_ID del codigo de grupo seleccionado en el combo Grupo
 * @param obj
 */
function loadLeaIdByCodGrupoComboItemDown(obj){
	var comboLea = obj.down('component[itemId/="front.panel.warrant.combo.leas"]');
	
	Ext.Ajax.request({
		url : '/FrontDAPI/GetLeaFromUserGroup',
		method: 'POST',
		params: 
	  	  { 
			cod_grupo: obj.down('component[itemId/="front.panel.warrant.combo.group"]').getValue()
	  	  },
	  	success: function(response){
			var json = doJSON(response.responseText);
			if(json.success){
				var lea_alias = getParametro(json.parametros, "lea_alias");
				
				/*Si tenemos datos de lea en el directorio activo, los cargamos en el combo y verificamos
				con la configuracion del directorio activo si el usuario tiene permiso para editar o no el combo*/
				if(lea_alias.valor!='' && lea_alias.valor!=null){
					/*Cargamos el combo de leas y le asignamos el valor recuperado del directorio activo*/
					comboLea.store.load({
						callback : function(records, options, success) {
							comboLea.setValue(lea_alias.valor);
						}
					});
				}else{
					comboLea.clearValue();
			
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=ERROR al recuperar el lea_alias del grupo del usuario en el AD&audit=false',
						method: 'POST'
					});
				}
				
			}else{
				comboLea.clearValue();
			
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR al recuperar el lea_alias del grupo del usuario en el AD&audit=false',
					method: 'POST'
				});
			}

		},
		failure: function (response){	
			comboLea.clearValue();
					        			
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR al recuperar el lea_alias del grupo del usuario en el AD&audit=false',
				method: 'POST'
			});
		}
	});
}