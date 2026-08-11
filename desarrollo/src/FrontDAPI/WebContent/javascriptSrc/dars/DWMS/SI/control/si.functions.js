function getFormId(){
	return 'sgiMainForm';
}

sgi.getForm = function getForm(){
	var sgiForm = Ext.create('sgi.mainForm', {
		id: Ext.id()+'_'+getFormId(),
		itemId: Ext.id()+'_sgi.form.inc'
	});
	//Al abrir el formulario por primera vez definimos el modo del mismo como creacion.
	sgiForm.setFormMode(front.globalVariables.formModeCreation);
	//console.log(sgiForm.customFormAttr.formMode);
	return sgiForm;
};

sgi.checkSession = function checkSession(){
	Ext.Ajax.request({
		url: 'CheckLiveSession',
		success: function(sessionResponse) {
			try{
				var jsoSession = JSON.parse(sessionResponse.responseText);
				if(jsoSession.success){
					//console.info("prueba de sesiones - success - O.K");
				}
			}catch(e){
				//console.info("prueba de sesiones - catch - K.O");
				sessionExpWindow();
			}
		}
	});
};


//Abre la ventana con las incidencias correspondientes a la peticion desde el -grid/formulario de peticion- de HIA
sgi.openIncidenceWindowHIA = function(component, requestId, reloadGrid){
	
	sgi.gridConfig_FilterRdhiRequestId = [{
		property: 'CD_REQUEST_ID',
		operator: '=',
		value: requestId,
		dbTable: 'INC_FIELD_DATA_CD',
		type: 'NUMERIC'
		}];
		
//	var gridInc = sgi.getGrid(sgi.getGridColumns(), sgi.gridConfig_FilterRdhiRequestId , false, sgi.incTypes.inc_cd);
//	
//	var panelInc = Ext.create('Ext.panel.Panel', {
//			itemId: 'panelInc',
//  			layout: 'fit',
//  			items: [
//  				gridInc
//  			]
//  		});
//	
//	gridInc.setRenderParent(gridInc.up('component[itemId="panelInc"]'));
	
	Ext.create('Ext.window.Window', {
		  title: front.multilanguage.rdhiControlModule.grid.titleIncidenceWindow[front.language],
		  itemId: 'windowIncHia',
		  closeAction:'destroy',
		  width: '100%',
		  height: '100%',
		  renderTo: component.id,
		  resizable: false,
		  maximizable: false,
		  draggable:false,
		  monitorResize:true,
		  maximized : true,
		  layout: 'fit',
		  items: [
	  				sgi.getGrid(sgi.getGridColumns(), sgi.gridConfig_FilterRdhiRequestId , false, sgi.incTypes.inc_cd)
		  ],
        listeners:{
      	  beforeclose: function(window,eOpts){ 
      		  //La variable reloadGrid indica si es necesario recargar el grid (llamada desde boton del grid) o no (llamada desde el boton de la ventana de formulario)
      		  component.unmask();
      		  if(reloadGrid){
      			  component.getStore().load();
      		  }
      	  },
      	  beforerender:function(window,eOpts){
      		  window.down('grid').setRenderParent(window);
      		  component.mask();
      	  }
        }
	}).show();
}


//Abre la ventana con las incidencias correspondientes a la peticion desde el -grid/formulario de peticion- de HI1
sgi.openIncidenceWindowHI1 = function (component, requestId, reloadGrid){
	
	sgi.gridConfig_FilterHi1RequestId = [{
		property: 'HI1_REQUEST_ID',
		operator: '=',
		value: requestId,
		dbTable: 'INC_FIELD_DATA_HI1',
		type: 'NUMERIC'
		}];
	
//	var gridInc = sgi.getGrid(sgi.getGridColumns(), sgi.gridConfig_FilterHi1RequestId , false, sgi.incTypes.inc_ilc);
	
//	var panelInc = Ext.create('Ext.panel.Panel', {
//			itemId: 'panelInc',
//  			layout: 'fit',
//  			items: [
//  				gridInc
//  			]
//  		});

	//gridInc.setRenderParent(gridInc.up('component[itemId="panelInc"]'));
	Ext.create('Ext.window.Window', {
		  title: front.multilanguage.hi1ControlModule.grid.titleIncidenceWindow[front.language],
		  itemId: 'windowIncHi1',
		  closeAction:'destroy',
		  width: '100%',
		  height: '100%',
		  renderTo: component.id,
		  resizable: false,
		  maximizable: false,
		  draggable:false,
		  monitorResize:true,
		  maximized : true,
		  layout: 'fit',
		  items: [
	  				sgi.getGrid(sgi.getGridColumns(), sgi.gridConfig_FilterHi1RequestId , false, sgi.incTypes.inc_ilc)
		  ],
          listeners:{
        	  beforeclose: function(window,eOpts){ 
        		  //La variable reloadGrid indica si es necesario recargar el grid (llamada desde boton del grid) o no (llamada desde el boton de la ventana de formulario)
        		  component.unmask();
        		  if(reloadGrid){
        			  component.getStore().load();
        		  }
        	  },
        	  beforerender:function(window,eOpts){
        		  window.down('grid').setRenderParent(window);
        		  component.mask();
        	  }
          }
	}).show();
}
