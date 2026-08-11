/* Definicion del formulario principal RDHI */
/* formulario principal */
Ext.define('drMainFormPanel', {
	extend: 'Ext.panel.Panel',
	initComponent: function() {
		var me = this;
		Ext.apply(me, {
			layout: 'border',
			items: [
			        Ext.create('drPanel', {
			        	id: me.id + '_warrantPetitionsForm',
			        	//layout: 'center',
			        	region: 'center',
			        	attributes: {
			        		fpId: me.id,
							onButtonClickedFunction : onButtonGuardarClicked,
			        		module: front.auditVariables.CD_MODULE,
			        		formToAddId: '',
			                formDateId: '',
			                gridId: '',
			                formMode: '',
			                gridCompHeight: rdhi.globalVariables.windowsHeight/3,
			                /*Atributo que utilizamos para indicar el modo del formulario de mandamiento,
		                	 * se usara para comprobaciones en el combo de sistema de monitorizacion*/
		                	warrantFormMode: rdhi.globalVariables.formModeCreation
			        	}
			        }),
			        Ext.create('front.panel.PDF', {
			        	id: me.id + '_PDF_panel',
						resizable: true,
						resizeHandles:'n',
			        	region: 'south',
			        	height: '25%',
			        	attributes:{
			        		warrant_id: null
			        	}
			        })
			   ],
			   listeners: {
				   beforerender: function(){
		     			/*Para borrar el pequeño toolbar que aparece debajo del formulario del Mandamiento Judicial
						 * correspondiente al boton de Editar*/
						var warrantForm = Ext.getCmp(me.id + '_warrantPanelForm');
						warrantForm.dockedItems.getAt(0).hide();
		     		}
			   }
			            
		}
		);
		me.callParent(arguments);
	}
});