/**
 * Funcion que crea y devuelve el formulario de copia de peticiones a partir de un mandamiento.
 * @param component
 * @param record
 * @param dynamicId
 * @returns
 */
function getCopyForm(component, record, dynamicId){
	
	var form = 
		Ext.create('Ext.form.Panel',{
			itemId: 'copy.warrant.form',
			region: 'north',
			width: '100%',
			bodyPadding: '10%',
			layout:{
				type: 'table',
				columns: 2,
				tdAttrs: { style: 'padding: 0 10px;' }
			},
			defaults: {
				labelAlign: 'top',
				anchor: '100%',
				width: '100%',
				labelCls: 'label_bold_style'
			},
			items:[

			       Ext.create('front.ComboCsps', {
			    	   store: Ext.create('front.StoreCsps.Pagin', {}),
			    	   pageSize: 20,
			    	   itmeId: 'copy.warrant.csp.combo',
			    	   name: 'CSP_ID',
			    	   colspan: 1,
			    	   labelSeparator: "",
			    	   emptyText: 'Seleccione Operadora...',
			    	   fieldLabel: '<b>'+front.multilanguage.frontDAPI.warrantForm.csp[front.language]+'</b>',
			    	   allowBlank: false,
			    	   //propiedad para no tener en cuenta este campo al realizar el submit del formulario.
			    	   submitValue : false
			       })
			       //ADJUNTO DEL MANDAMIENTO
			       ,
			       {
			    	   xtype: 'form',
			    	   colspan: 1,
			    	   flex: 1,
			    	   anchor: '100%',
			    	   itemId: 'warrant.file.form',
			    	   defaults: {
							labelAlign: 'top',
							anchor: '100%',
							width: '100%',
							labelCls: 'label_bold_style'
						},
			    	   items:[
					       Ext.create('front.fileField', {
					    	   itemId: 'warrant.fileField',
					    	   name: 'WARRANT_ATTACH',
					    	   labelAlign: 'top',
					    	   labelCls: 'label_bold_style',
					    	   fieldLabel: 'Adjunto del mandamiento judicial',
					    	   allowBlank: false,
					    	   flex: 1,
					    	   buttonText: 'Seleccione Archivo...',
					    	   clearOnSubmit: false,
					    	   style: 'margin: 0px 10px 0px 0px',
					    	   listeners: {
					    		   change: function(fld, value) {
					    			   fld.setRawValue(getFileNameValue(value));
					    			   var window = fld.up('window');
					    			   loadWarrantFile(window, dynamicId);
					    		   }
					    	   }
					       })
			       ]
			       //,
			       },
			       //id en un campo oculto
			       {
			    	   xtype: 'numberfield',
			    	   id: dynamicId+'_warrantAttachmentId',
			    	   itemId: 'hidden_warrant_attach_id',
			    	   name: 'WARRANT_ATTACHMENT_ID',
			    	   labelSeparator : "",
			    	   hidden: true,
			    	   allowBlank: false,
			    	   //propiedad para no tener en cuenta este campo al realizar el submit del formulario.
			    	   submitValue : false
			       }
			       ]
		});
	return form;
}


/**
 * Funcion que crea y muestra la ventana de copia del mandamiento
 */
function openCopyWarrantWindow(component, record){

	var dynamicId = Ext.id();

	Ext.create('Ext.window.Window',{
		title: 'Copiando el mandamiento: ' +record.get('WARRANT_ID_XML'),
		closeAction:'destroy',
		itemId: dynamicId +'_copyWindow',
		renderTo: component.id,
		resizable: false,
		maximizable: false,
		draggable:false,
		monitorResize:true,
		layout: 'border',
		closable : false,
		maximized: true,
		autoShow: true,
		constrain: true,
		toFrontOnShow: true,
		alwaysOnTop: true,
		items: [

		        getCopyForm(component, record, dynamicId),
		        getRequestsPanel(this.id, record.get('WARRANT_PK_ID'), component.up('panel').id, component),
		        {
		        	xtype: 'panel',
		        	height: '10%',
		        	region: 'south',
		        	layout: {
		        		type: 'hbox',
		        		align: 'middle',
		        		align: 'center',
		        		pack: 'center',
		        		vertical: true
		        	},
		        	//layout: 'center',
		        	defaults: {
						labelCls: 'label_bold_style'
					},
		        	items:[
		        	       {
		        	    	   xtype: 'label',
		        	    	   cls: 'label_bold_style',
		        	    	   itemId: 'copy.request.DR.count.label',
		        	    	   width: '100%',
		        	    	   text: 'Se copiaran 0 peticiones de Conservacion de datos',
		        	    	   region: 'south',
		        	    	   flex: 1
		        	       },
		        	       {
		        	    	   xtype: 'label',
		        	    	   cls: 'label_bold_style',
		        	    	   itemId: 'copy.request.ILC.count.label',
		        	    	   width: '100%',
		        	    	   text: 'Se copiaran 0 peticiones de Intervencion de datos',
		        	    	   region: 'south',
		        	    	   flex: 1
		        	       },
		        	       ]
		        },
		        
		        //Panel PDF
		        Ext.create('front.panel.PDF', {
		        	itemId: 'PDF.panel',
		        	id: dynamicId + '_PDF_panel',
		        	resizable: true,
		        	resizeHandles:'n',
		        	region: 'south',
		        	height: '25%',
		        	attributes:{
		        		warrant_id: null
		        	}
		        })   
		        ]
	,
	buttons: [
	          {
	        	  xtype: 'frontButton',
	        	  text: front.multilanguage.warrantModule.copyWarrant.copyButton[front.language],
	        	  hidden: false,
	        	  itemId: 'copy.warrant.button',
	        	  formBind: true,
	        	  handler : function(button){
	        		  //openCopyWarrantWindow( button.up('window'), record, '75%', '75%');
	        	  }
	          },
	          {
	        	  xtype: 'frontButton',
	        	  text: front.multilanguage.warrantModule.copyWarrant.closeButton[front.language],
	        	  hidden: false,
	        	  itemId: 'close.copy.window.button',
	        	  handler : function(button){
	        		  button.up('window').close();
	        	  }
	          }

	          ]
	,
	listeners:{
		afterRender: function(window){
			component.mask();
		},
		beforeClose: function (window){
			component.unmask();
		}
	}
	}
	);
}