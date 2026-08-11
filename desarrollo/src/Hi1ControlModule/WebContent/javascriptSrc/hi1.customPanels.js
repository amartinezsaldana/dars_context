/**
 * Definicion del panel principal del formulario de HI1
 * @returns
 */
function getMainPanel(){
	
	var id = Ext.id() + '_' +getMainPanelId();
	
	hi1MainPanel = Ext.create('Ext.panel.Panel',{
		id: id,
     	layout:'border',
     	/* Pasamos el id del grid como atributo para poder manipular componentes con ids dinamicos.
		 * Propiedad del formulario utilizada para que al comprobar si han cambiado campos con 
		 * la funcion form.isDirty() o se haga un form.reset(), se usen los originalValues fijados
		 * de cada campo en lugar de los valores iniciales al crear el formulario por primera vez. */
     	region: 'center',
		trackResetOnLoad : true,
     	items: [    
				//Panel con los 3 elementos
				Ext.create('ilcPanel',{
					region: 'center',
					attributes: {
						fpId: id
					}
				}),
     	    	//Panel con la visualizacion del PDF
     	    	Ext.create( 'front.panel.PDF',{
	    			id: id + '_PDF_panel',
	    			region: 'south',
	    			height: '25%',
		        	attributes:{
		        		//Pasamos como parametro el warrant_attach_id
		        		warrant_id: null
		        	}
		        })
			
     	],     	
     	listeners: {
     		beforerender: function(){
     			/*Para borrar el pequeño toolbar que aparece debajo del formulario del Mandamiento Judicial
				 * correspondiente al boton de Editar*/
				var warrantForm = Ext.getCmp(id + '_warrantFormPanel');
				warrantForm.dockedItems.getAt(0).hide();
     		}
     	}
     });
	
	return hi1MainPanel;
}

function getMainPanelId(){
	return 'hi1MainFormPanel';	
}