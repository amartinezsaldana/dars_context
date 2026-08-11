function openIncDataWindow(grid, component, incData, formMode){
	
	var incTypeId = incData.INC_TYPE_ID;
	var sgiForm = Ext.create('sgi.mainForm',{
		id: Ext.id()+'_from_sgiModule_',
		itemId: 'sgi.form.inc'
	});

	if(incTypeId != null && typeof incTypeId != 'undefined'){
		sgiForm.setIncTypeParam(incTypeId);
	}
	sgiForm.setFormMode(formMode);
	sgiForm.setItemToLoadId(incData.INC_PK_ID);

	//En caso de que haya algun usuario editando la peticion, lo incluimos en el titulo
	var titleConcat='';
	if(null != incData.EDITING_USER_CODE && incData.EDITING_USER_CODE != ''){
		titleConcat = ' -- En edici&oacuten por el usuario: ' +incData.EDITING_USER_CODE; 
	}

	var window = Ext.create('Ext.window.Window', {
		title: 'Datos de la Incidencia: '+ incData.REFERENCE_NUMBER + titleConcat ,
		layout: 'fit',
		resizable: false,
		draggable: false,
		renderTo: component.id,
		monitorResize : true,
		closeAction: 'destroy',
		maximized : true,
		alwaysOnTop : true,
		items:[
		       sgiForm
		       ],
		       listeners: {
		    	   beforeclose: function(window){
		    		   component.unmask();  
		    		   front.reloadGrid(grid);
		    	   },
				   beforerender: function(){
					   component.mask();
				   }
		       }
	});
	window.show();
}


/*Ventana custom para el rechazo y el cierre de las incidencias.*/
Ext.define('Ext.window.sgiAction', {
	extend: 'Ext.window.Window',
	initComponent: function() {
		var customWin = this;
		Ext.apply(customWin, {
			layout: 'fit',
			resizable: false,
			draggable: false,
			//renderTo: component.id,
			monitorResize : false,
			closeAction: 'destroy',
			alwaysOnTop : true,
			closable: false,
			width: '75%',
			height: '30%',
			bodyPadding: '10%'
		});
		customWin.callParent([arguments]);
	}
});


/**
 * Funcion para mostrar la ventana de rechazo de una peticion
 * @param sgiMainForm
 */
sgi.openRejectWin = function openRejectIncWindow(sgiMainForm){
	
	var incPkId = sgiMainForm.down('component[itemId=".field.incPkId"]').getValue();
	
	var rejectForm = Ext.create('Ext.form.rejectInc', {
		buttonAlign : 'center',
		dockedItems: [{
			xtype: 'toolbar',
			dock: 'bottom',
			layout: { 
				pack: 'end' 
			}, 
			items: [
			        {
			        	xtype: 'frontButton',
			        	text: front.multilanguage.sgi.incidenceForm.buttons.rejectInc_text[front.language],
			        	formBind: true,
			        	itemId: 'confirm.reject.form.button',
			        	handler : function(){
			        		var rejectForm = this.up('component[itemId="sgi.subForm.attach.reject"]');
			        		
			        		var attachField = rejectForm.down('component[itemId/=".field.rejectTextArea"]');
			        		var hiddenAttIdField = rejectForm.down('component[itemId/=".field.rejectAttachId"]');
			        		var commentField = rejectForm.down('component[itemId/=".field.rejectFile"]');
			        		
			        		//Comprobamos si algunos de los campos tiene valor y si ninguno los tiene informamos al usuario
			        		if(attachField.getValue()!=null && attachField.getValue()!=''    || 
			        			( commentField.getValue()!= null && commentField.getValue()!=''&& hiddenAttIdField.getValue!=0) ){

				        		sgi.rejectInc(incPkId, rejectForm, sgiMainForm);
				        		
			        		}else{
			        			var title = front.multilanguage.sgi.messages.windowText.title_warning[front.language];
	        					var msgWarning = front.multilanguage.sgi.messages.windowText.msg_reject_inc_alert[front.language];
	        					createMsgWindow(title, msgWarning ,rejectForm.id, front.windowsType.warning);
			        		}
			        		
			        	}
			        },
			        {
			        	xtype: 'frontButton',
			        	text: front.multilanguage.sgi.incidenceForm.buttons.cancel_text[front.language],
			        	itemId: 'cancel.reject.form.button',
			        	handler : function(){
			        		this.up('window').close();
			        	}
			        }
			        ]
		}]
	});
	var dateField = rejectForm.down('component[itemId/=".field.date.reject"]');
	var hourField = rejectForm.down('component[itemId/=".field.hour.reject"]');

	//Ocultamos los campos de hora y de fecha
	dateField.setHidden(true);
	hourField.setHidden(true);

	var rejectIncWindow = Ext.create('Ext.window.sgiAction', {
		
		title: 'Rechazo de la Incidencia',
		renderTo: sgiMainForm.id,
		items:[
		       rejectForm
		       ],
		       listeners: {
		    	   beforerender: function(window){
		    		   sgiMainForm.up('window').mask();
		    	   },
		    	   beforeclose: function(window){
		    		   sgiMainForm.up('window').unmask();
		    	   }
		       }
	});
	rejectIncWindow.show();
};

/**
 * Funcion para crear y mostrar la ventana de cierre de una peticion.
 * @param sgiMainForm
 */
sgi.openCloseWin = function openCloseIncWindow(sgiMainForm){
	
	var incPkId = sgiMainForm.down('component[itemId=".field.incPkId"]').getValue();
	
	var closeForm = Ext.create('Ext.form.closeInc', {
		buttonAlign : 'right',
		dockedItems: [{
			xtype: 'toolbar',
			dock: 'bottom',
			layout: { 
				pack: 'end' 
			}, 
			items: [
			        {
			        	xtype: 'frontButton',
			        	text: front.multilanguage.sgi.incidenceForm.buttons.closeInc_text[front.language],
			        	formBind: true,
			        	itemId: 'confirm.close.form.button',
			        	handler : function(){
			        		var closeForm = this.up('component[itemId="sgi.subForm.attach.close"]');
			        		
			        		var attachField = closeForm.down('component[itemId/=".field.closeTextArea"]');
			        		var hiddenAttIdField = closeForm.down('component[itemId/=".field.closeAttachId"]');
			        		var commentField = closeForm.down('component[itemId/=".field.closeFile"]');
			        		
			        		//Comprobamos si algunos de los campos tiene valor y si ninguno los tiene informamos al usuario
			        		if(attachField.getValue()!=null && attachField.getValue()!=''    || 
			        			( commentField.getValue()!= null && commentField.getValue()!=''&& hiddenAttIdField.getValue!=0) ){

				        		sgi.closeInc(incPkId, closeForm, sgiMainForm);
				        		
			        		}else{
			        			var title = front.multilanguage.sgi.messages.windowText.title_warning[front.language];
	        					var msgWarning = front.multilanguage.sgi.messages.windowText.msg_close_inc_alert[front.language];
	        					createMsgWindow(title, msgWarning ,closeForm.id, front.windowsType.warning);
			        		}
			        	}
			        },
			        {
			        	xtype: 'frontButton',
			        	text: front.multilanguage.sgi.incidenceForm.buttons.cancel_text[front.language],
			        	itemId: 'cancel.close.form.button',
			        	handler : function(){
			        		this.up('window').close();
			        	}
			        }
			        ]
		}]
	});
	
	var dateField = closeForm.down('component[itemId/=".field.date.close"]');
	var hourField = closeForm.down('component[itemId/=".field.hour.close"]');
	
	//Ocultamos los campos de fecha y hora
	dateField.setHidden(true);
	hourField.setHidden(true);

	var closeIncWindow = Ext.create('Ext.window.sgiAction', {
		title: 'Cierre de la Incidencia',
		renderTo: sgiMainForm.id,
		items:[
		       closeForm
		       ],
		       listeners: {
		    	   beforerender: function(window){
		    		   sgiMainForm.up('window').mask();
		    	   },
		    	   beforeclose: function(window){
		    		   sgiMainForm.up('window').unmask();
		    	   }
		       }
	});
	closeIncWindow.show();
};