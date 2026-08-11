/**
*funcion para crear la ventana de copia de peticiones de hi1
*
*/
function copyWarrantHi1RequestWindow(warrantPkId, panelUp){

	var warrantPanel = Ext.create('warrant.panel', {
		padding: '5 10 0 10',
		moduleId : front.auditVariables.ILC_MODULE,
	});
	
	var window = Ext.create('Ext.window.Window', {
								title: 'Copia De Peticiones',
            					resizable: false,
            					draggable: false,
            					itemId: 'warrantWindow',
            					layout: 'border',
            					monitorResize : true,
            					closeAction: 'destroy',
            					maximized : true,
            					renderTo: panelUp.id,
            					Nmask: 0,
            					winMask: function(){
            						if(this.Nmask==0){
            							   this.Nmask++;
            							   this.down('component[itemId/="warrant.panel"]').mask('Cargando...');
            						   }else{
            							   this.Nmask++;
            						   }
            					},
            					winUnMask: function(){
     							   if(this.Nmask<=1){
     								   this.Nmask--;
     								   this.down('component[itemId/="warrant.panel"]').unmask();
     							   }else{
     								   this.Nmask--;
     							   }
            					},
            					items:[
            					       Ext.create('Ext.form.Panel', {
            					    	   region: 'center',
            					    	   itemId: 'formCopyContainer',
            					    	   autoScroll: true,
            					    	   minHeight: 200,
            					    	   layout: {
                       					    type: 'vbox',
                       					    align : 'stretch',
                       					    pack  : 'center',
                       					},
            					    	   items:[
            					    	          warrantPanel,
            					    	          getGidCopyHi1Req(warrantPkId, warrantPanel),
            					    	          getGridCopyWarrant(warrantPkId, warrantPanel)
            					    	          ],
            					       }),
         										
	            					       Ext.create('front.panel.PDF', {
	            					    	  	  itemId: 'PDF.panel',            					    	        	  
	            					    	  	  resizable: false,
	            					    	  	  resizeHandles:'n',
	            					    	  	  collapsible:true,
		            					    	  split:  {
		            					    	  	collapsible: false
		            					    	  },
	            					    	  	  region: 'south',
	            					    	  	  attributes:{
	            					    	  		  warrant_id: null
	            					    	  	  }
	            					    	    }),
            					       ],
            					       buttons: [
            					    	          {
            					    	        	  xtype: 'frontButton',
            					    	        	  text: front.multilanguage.warrantModule.copyWarrant.copyButton[front.language],
            					    	        	  hidden: false,
            					    	        	  itemId: 'copy.warrant.buttonCopy',
            					    	        	  formBind: true,
            					    	        	  disabled: true,
            					    	        	  handler : function(button){
            					    	        		  if(window.down('component[itemId/="PDF.panel"]') != null){
  		        	        	        					resetPDFPanel(window.down('component[itemId/="PDF.panel"]'));
  		        	        	        					}
            					    	        		  window.down('component[itemId/="gridCopyWarrant"]').getSelectionModel().clearSelections();
            					    	        		  
            					    	        		  if(front.globalVariables.isAPI==='true'){
            					    	        			  // llamada a funcion que llama cuando es API 
            					    	        			  //frontCopyHi1Request( window, front.auditVariables.ILC_MODULE, true, panelUp );
            					    	        			  var warrantStore = window.down('component[itemId/="gridCopyWarrant"]').getStore();
            					    	        			  var hi1RequestStore = window.down('component[itemId/="gridCopyHi1Req"]').getStore();
            					    	        			  
            					    	        			  processCopyHi1Form(warrantStore, panelUp.id);
            					    	        			  
            					    	        		  }else{
            					    	        			copyWarrants(window, front.auditVariables.ILC_MODULE, true, panelUp);  
            					    	        		  }
            					    	        		  
            					    	        	  }
            					    	          }
            					    	          ],
            					       listeners: {
            					    	   afterRender: function(copyWindow){
            					    		   
    										Ext.Ajax.request({				// Llamar al servlet para que cargue los datos antes de mostrarlos.
    	     									url : '/RdhiControlModule/LoadWarrantData',
    	     									method: 'POST',
    	     									params: {
    	     										warrantPkId: warrantPkId	// Pasamos el parametro PK_ID
    	     									},success: function (result, request) {
    	     										var json2 = doJSON(result.responseText);
    	     										
    	    										var modelo = Ext.create('TextWarrantsFields', {
    	    											COD_GRUPO: json2.COD_GRUPO,
    	    											PROCEDURE_NUMBER: json2.PROCEDURE_NUMBER,
    	    											NUM_REF_INTERNA: json2.NUM_REF_INTERNA,
    	    											WARRANT_DOCUMENT_DATE: json2.WARRANT_DOCUMENT_DATE,
    	    											WARRANT_ID_XML: json2.WARRANT_ID_XML
    	    								        });
    	    										var comboProvincias = copyWindow.down('component[itemId/="panel.warrant.combo.provincies"]');
    	    										var comboTowns = copyWindow.down('component[itemId/="panel.warrant.combo.towns"]');
    	    										var comboJuzge = copyWindow.down('component[itemId/="front.panel.warrant.combo.courts"]');
    	    										var comboProcedureType = copyWindow.down('component[itemId/="front.panel.warrant.combo.procedureTypes"]');
    	    										var comboLeas = copyWindow.down('component[itemId/="front.panel.warrant.combo.leas"]');
    	    										
    	    										loadProvinceWCombo(comboProvincias, json2.PROVINCE_CODE);
    	    										loadTownWCombo(comboTowns, json2);
    	    										loadCourtWCombo(comboJuzge, json2);
    	    										loadProcedureTypeWCombo(comboProcedureType, json2.PROCEDURE_TYPE_ID);
    	    										loadLeaWCombo(comboLeas, json2.LEA_ALIAS);
    	    										
    	    										var comboGrupos = copyWindow.down('component[itemId/="front.panel.warrant.combo.group"]');
    	    										//Inicializamos el formulario con los datos del record
    	    										copyWindow.down('component[itemId/="formCopyContainer"]').loadRecord(modelo);
    	    										
    	    										loadGruposWCombo(comboGrupos, json2.COD_GRUPO)
    	    										comboGrupos.setEditable(false);
    	    										comboGrupos.setReadOnly(true);
    	     									}
    	            					});
            					       },
            							beforeclose: function (){
            								upGridId = panelUp.items.keys[0];
            								Ext.getCmp(upGridId).store.load();
            							}
            						 }
            				});

	return window;
}

